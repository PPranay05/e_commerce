import java.util.ArrayList;

public class Cart {
    ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {

        products.add(product);

        System.out.println(product.name + " added to cart");
    }

    public void showCart() {

        double total = 0;

        System.out.println("\nCart Items:");

        for(Product p : products) {

            System.out.println(p.name + " - Rs." + p.price);

            total = total + p.price;
        }

        System.out.println("Total Amount = Rs." + total);
    }
}