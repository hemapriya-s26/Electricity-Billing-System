import java.util.ArrayList;

public class Bill {

    private String customerId;
    private String customerName;
    private String meterNumber;
    private int units;
    private double amount;

    // Store bills in memory
    private static ArrayList<Bill> bills = new ArrayList<>();

    // Constructor
    public Bill(String customerId, String customerName,
                String meterNumber, int units, double amount) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.meterNumber = meterNumber;
        this.units = units;
        this.amount = amount;
    }

    // Get customer ID
    public String getCustomerId() {
        return customerId;
    }

    // Get customer name
    public String getCustomerName() {
        return customerName;
    }

    // Get meter number
    public String getMeterNumber() {
        return meterNumber;
    }

    // Get units
    public int getUnits() {
        return units;
    }

    // Get bill amount
    public double getAmount() {
        return amount;
    }

    // Save bill
    public static void addBill(Bill bill) {
        bills.add(bill);
    }

    // Get all bills
    public static ArrayList<Bill> getBills() {
        return bills;
    }
}