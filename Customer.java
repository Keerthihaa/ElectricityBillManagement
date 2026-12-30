
abstract class Customer implements BillCalculable, Comparable<Customer> {

    private int customerId;
    private String customerName;
    private String address;
    private int unitsConsumed;

    public Customer(int customerId, String customerName,
                    String address, int unitsConsumed)
                    throws InvalidCustomerException {

        if (customerId <= 0) {
            throw new InvalidCustomerException(
                "Customer ID must be positive."
            );
        }

        if (customerName == null || customerName.trim().isEmpty()) {
            throw new InvalidCustomerException(
                "Customer name cannot be empty."
            );
        }

        if (address == null || address.trim().isEmpty()) {
            throw new InvalidCustomerException(
                "Address cannot be empty."
            );
        }

        if (unitsConsumed < 0) {
            throw new InvalidCustomerException(
                "Units consumed cannot be negative."
            );
        }

        this.customerId = customerId;
        this.customerName = customerName.trim();
        this.address = address.trim();
        this.unitsConsumed = unitsConsumed;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getAddress() {
        return address;
    }

    public int getUnitsConsumed() {
        return unitsConsumed;
    }

    public abstract String getCustomerType();

    public void displayCustomerDetails() {
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Address       : " + address);
        System.out.println("Customer Type : " + getCustomerType());
        System.out.println("Units Consumed: " + unitsConsumed);
    }

    @Override
    public int compareTo(Customer otherCustomer) {
        return Integer.compare(
            this.customerId,
            otherCustomer.customerId
        );
    }
}


// Child class 1
class HomeCustomer extends Customer {

    private final double ratePerUnit = 5.0;

    public HomeCustomer(int id, String name, String address, int units)
            throws InvalidCustomerException {
        super(id, name, address, units);
    }

    @Override
    public double calculateBill() {
        return getUnitsConsumed() * ratePerUnit;
    }

    @Override
    public String getCustomerType() {
        return "Home";
    }
}


// Child class 2
class ShopCustomer extends Customer {

    private final double ratePerUnit = 8.0;

    public ShopCustomer(int id, String name, String address, int units)
            throws InvalidCustomerException {
        super(id, name, address, units);
    }

    @Override
    public double calculateBill() {
        return getUnitsConsumed() * ratePerUnit;
    }

    @Override
    public String getCustomerType() {
        return "Shop";
    }
}


// Child class 3
class FactoryCustomer extends Customer {

    private final double ratePerUnit = 10.0;

    public FactoryCustomer(int id, String name, String address, int units)
            throws InvalidCustomerException {
        super(id, name, address, units);
    }

    @Override
    public double calculateBill() {
        return getUnitsConsumed() * ratePerUnit;
    }

    @Override
    public String getCustomerType() {
        return "Factory";
    }
}
