
public class ElectricityBill {

    private int billId;
    private Customer customer;
    private double billAmount;
    private boolean paymentStatus;

    public ElectricityBill(int billId, Customer customer) {
        this.billId = billId;
        this.customer = customer;
        this.billAmount = customer.calculateBill();
        this.paymentStatus = false;
    }

    public int getBillId() {
        return billId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBillAmount() {
        return billAmount;
    }

    public boolean isPaid() {
        return paymentStatus;
    }

    public boolean markAsPaid() {
        if (paymentStatus) {
            return false;
        }

        paymentStatus = true;
        return true;
    }

    public void printBill() {
        System.out.println("\n========== ELECTRICITY BILL ==========");
        System.out.println("Bill ID       : " + billId);
        customer.displayCustomerDetails();
        System.out.printf("Bill Amount   : Rs. %.2f%n", billAmount);
        System.out.println("Payment Status: "
                + (paymentStatus ? "Paid" : "Not Paid"));
        System.out.println("======================================");
    }
}
