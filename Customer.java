public class Customer {

    String customerName;

    
    public Customer(String customerName) {

        this.customerName = customerName;
    }

    // Display customer details
    public void showCustomer() {

        System.out.println("Customer Name: " + customerName);
    }
}