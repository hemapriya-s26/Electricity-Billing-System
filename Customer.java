import java.util.ArrayList;

public class Customer {

    // Customer details
    private String customerId;
    private String name;
    private String address;
    private String phone;
    private String meterNumber;

    // Store customers in memory
    private static ArrayList<Customer> customers = new ArrayList<>();

    // Constructor
    public Customer(String customerId, String name,
                    String address, String phone, String meterNumber) {

        this.customerId = customerId;
        this.name = name;
        this.address = address;
        this.phone = phone;
        this.meterNumber = meterNumber;
    }

    // Get customer details
    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }

    public String getMeterNumber() {
        return meterNumber;
    }

    // Add customer
    public static void addCustomer(Customer customer) {
        customers.add(customer);
    }

    // Get all customers
    public static ArrayList<Customer> getCustomers() {
        return customers;
    }

    // Find customer using ID
    public static Customer findCustomer(String id) {

        for (Customer c : customers) {

            if (c.getCustomerId().equals(id)) {
                return c;
            }
        }

        return null;
    }
}