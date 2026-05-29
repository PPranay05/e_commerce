public class Main {

    public static void main(String[] args) {

        
        Customer customer1 = new Customer("Pranay");

        customer1.showCustomer();

        Product p1 = new Product(101, "Laptop", 55000);

        Product p2 = new Product(102, "Mouse", 700);

        Product p3 = new Product(103, "Keyboard", 1200);

        
        System.out.println("\nAvailable Products:");

        p1.displayProduct();
        p2.displayProduct();
        p3.displayProduct();

        
        Cart cart = new Cart();

        
        cart.addProduct(p1);
        cart.addProduct(p2);


        cart.showCart();
    }
}