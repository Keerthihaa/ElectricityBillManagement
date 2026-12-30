
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;

public class ElectricityManagement {

    private GenericRepository<Customer> customerRepository =
            new GenericRepository<>();

    private GenericRepository<ElectricityBill> billRepository =
            new GenericRepository<>();

    private HashMap<Integer, Customer> customerMap =
            new HashMap<>();

    private int nextBillId = 1001;


    // Register customer
    public void registerCustomer(Customer customer)
            throws DuplicateCustomerException {

        if (customerMap.containsKey(customer.getCustomerId())) {
            throw new DuplicateCustomerException(
                "Customer ID already exists."
            );
        }

        customerRepository.add(customer);
        customerMap.put(customer.getCustomerId(), customer);

        System.out.println("Customer registered successfully!");
    }


    // Search customer
    public Customer searchCustomer(int customerId)
            throws CustomerNotFoundException {

        Customer customer = customerMap.get(customerId);

        if (customer == null) {
            throw new CustomerNotFoundException(
                "Customer not found with ID: " + customerId
            );
        }

        return customer;
    }


    // Generate bill
    public ElectricityBill generateBill(int customerId)
            throws CustomerNotFoundException,
                   BillAlreadyExistsException {

        Customer customer = searchCustomer(customerId);

        for (ElectricityBill bill : billRepository.getAll()) {
            if (bill.getCustomer().getCustomerId() == customerId) {
                throw new BillAlreadyExistsException(
                    "A bill already exists for this customer."
                );
            }
        }

        ElectricityBill newBill =
                new ElectricityBill(nextBillId, customer);

        billRepository.add(newBill);
        nextBillId++;

        System.out.println("Bill generated successfully!");
        return newBill;
    }


    // Find bill
    public ElectricityBill findBillById(int billId)
            throws BillNotFoundException {

        for (ElectricityBill bill : billRepository.getAll()) {
            if (bill.getBillId() == billId) {
                return bill;
            }
        }

        throw new BillNotFoundException(
            "Bill not found with ID: " + billId
        );
    }


    // Display particular bill
    public void displayBill(int billId)
            throws BillNotFoundException {

        findBillById(billId).printBill();
    }


    // Display all bills
    public void displayAllBills() {

        if (billRepository.isEmpty()) {
            System.out.println("No bills available.");
            return;
        }

        for (ElectricityBill bill : billRepository.getAll()) {
            bill.printBill();
        }
    }


    // Make payment
    public void makePayment(int billId)
            throws BillNotFoundException {

        ElectricityBill bill = findBillById(billId);

        if (bill.markAsPaid()) {
            System.out.println("Payment completed successfully!");
        } else {
            System.out.println("This bill has already been paid.");
        }
    }


    // Display unpaid bills
    public void displayUnpaidCustomers() {

        boolean unpaidFound = false;

        System.out.println("\n========== UNPAID BILLS ==========");

        for (ElectricityBill bill : billRepository.getAll()) {

            if (!bill.isPaid()) {
                unpaidFound = true;

                System.out.println(
                    "Bill ID: " + bill.getBillId()
                    + " | Customer: "
                    + bill.getCustomer().getCustomerName()
                    + " | Amount: Rs. "
                    + bill.getBillAmount()
                );
            }
        }

        if (!unpaidFound) {
            System.out.println("No unpaid bills found.");
        }

        System.out.println("==================================");
    }


    // Sort customers by ID
    public void sortCustomers() {

        ArrayList<Customer> customers =
                customerRepository.getAll();

        if (customers.isEmpty()) {
            System.out.println("No customers available.");
            return;
        }

        Collections.sort(customers);

        System.out.println("\n========== CUSTOMER LIST ==========");

        for (Customer customer : customers) {
            System.out.println(
                customer.getCustomerId() + " - "
                + customer.getCustomerName()
            );
        }
    }


    // Display all customers
    public void displayAllCustomers() {

        if (customerRepository.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }

        for (Customer customer : customerRepository.getAll()) {
            System.out.println("\n--------------------------------");
            customer.displayCustomerDetails();
        }
    }


    // Read integer input safely
    public static int readInteger(Scanner scanner, String message) {

        while (true) {
            System.out.print(message);

            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }


    // Main menu
    public void showMenu() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n========================================");
            System.out.println("       ELECTRICITY BILL MANAGEMENT");
            System.out.println("========================================");
            System.out.println("1. Register Customer");
            System.out.println("2. Generate Electricity Bill");
            System.out.println("3. Display Particular Bill");
            System.out.println("4. Display All Bills");
            System.out.println("5. Make Payment");
            System.out.println("6. Display Unpaid Bills");
            System.out.println("7. Search Customer");
            System.out.println("8. Sort Customers");
            System.out.println("9. Display All Customers");
            System.out.println("0. Exit");
            System.out.println("========================================");

            int choice = readInteger(scanner, "Enter your choice: ");

            try {

                switch (choice) {

                    case 1:

                        int id = readInteger(scanner, "Enter customer ID: ");

                        System.out.print("Enter customer name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter address: ");
                        String address = scanner.nextLine();

                        int units = readInteger(
                            scanner, "Enter units consumed: "
                        );

                        System.out.println("\nSelect customer type:");
                        System.out.println("1. Home");
                        System.out.println("2. Shop");
                        System.out.println("3. Factory");

                        int type = readInteger(scanner, "Enter type: ");

                        Customer customer = null;

                        switch (type) {
                            case 1:
                                customer = new HomeCustomer(
                                    id, name, address, units
                                );
                                break;

                            case 2:
                                customer = new ShopCustomer(
                                    id, name, address, units
                                );
                                break;

                            case 3:
                                customer = new FactoryCustomer(
                                    id, name, address, units
                                );
                                break;

                            default:
                                System.out.println("Invalid customer type.");
                                break;
                        }

                        if (customer != null) {
                            registerCustomer(customer);
                        }

                        break;


                    case 2:

                        int customerId = readInteger(
                            scanner, "Enter customer ID: "
                        );

                        ElectricityBill generatedBill =
                                generateBill(customerId);

                        generatedBill.printBill();
                        break;


                    case 3:

                        int billId = readInteger(
                            scanner, "Enter bill ID: "
                        );

                        displayBill(billId);
                        break;


                    case 4:
                        displayAllBills();
                        break;


                    case 5:

                        int paymentBillId = readInteger(
                            scanner, "Enter bill ID for payment: "
                        );

                        makePayment(paymentBillId);
                        break;


                    case 6:
                        displayUnpaidCustomers();
                        break;


                    case 7:

                        int searchId = readInteger(
                            scanner, "Enter customer ID: "
                        );

                        Customer foundCustomer = searchCustomer(searchId);
                        foundCustomer.displayCustomerDetails();
                        break;


                    case 8:
                        sortCustomers();
                        break;


                    case 9:
                        displayAllCustomers();
                        break;


                    case 0:
                        System.out.println("Thank you. Exiting application.");
                        scanner.close();
                        return;


                    default:
                        System.out.println("Invalid menu choice.");
                }

            } catch (InvalidCustomerException
                    | DuplicateCustomerException
                    | CustomerNotFoundException
                    | BillAlreadyExistsException
                    | BillNotFoundException exception) {

                System.out.println("Error: " + exception.getMessage());
            }
        }
    }


    // Application entry point
    public static void main(String[] args) {

        ElectricityManagement management =
                new ElectricityManagement();

        management.showMenu();
    }
}
