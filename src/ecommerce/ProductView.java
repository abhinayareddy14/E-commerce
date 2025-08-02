package ecommerce;

import java.util.List;
import java.util.Scanner;

public class ProductView {
    private final Scanner scanner = new Scanner(System.in);

    public Product createProduct() {
        Product product = new Product();
        System.out.println("\n--- Enter Product Details ---");
        System.out.print("ID: ");
        product.setId(scanner.nextLine());
        System.out.print("Name: ");
        product.setName(scanner.nextLine());
        System.out.print("Brand: ");
        product.setBrand(scanner.nextLine());
        System.out.print("Category: ");
        product.setCategory(scanner.nextLine());
        System.out.print("Size: ");
        product.setSize(scanner.nextLine());
        System.out.print("Cost: ");
        product.setCost(Double.parseDouble(scanner.nextLine()));
        return product;
    }

    public void displayProducts(List<Product> products) {
        System.out.println("\n--- Product List ---");
        for (Product product : products) {
            System.out.println("ID: " + product.getId());
            System.out.println("Name: " + product.getName());
            System.out.println("Brand: " + product.getBrand());
            System.out.println("Category: " + product.getCategory());
            System.out.println("Size: " + product.getSize());
            System.out.println("Cost: ₹" + product.getCost());
            System.out.println("-----");
        }
    }

    public String getProductIdToUpdate() {
        System.out.print("Enter Product ID to update: ");
        return scanner.nextLine();
    }

    public void updateProductDetails(Product product) {
        System.out.println("Updating Product: " + product.getName());
        System.out.print("New Name: ");
        product.setName(scanner.nextLine());
        System.out.print("New Brand: ");
        product.setBrand(scanner.nextLine());
        System.out.print("New Category: ");
        product.setCategory(scanner.nextLine());
        System.out.print("New Size: ");
        product.setSize(scanner.nextLine());
        System.out.print("New Cost: ");
        product.setCost(Double.parseDouble(scanner.nextLine()));
    }

    public String getProductIdToAddToCart() {
        System.out.print("Enter Product ID to add to cart: ");
        return scanner.nextLine();
    }

    public void showCart(List<Product> cart) {
        double total = 0;
        System.out.println("\n--- Cart Items ---");
        for (Product product : cart) {
            System.out.println("Name: " + product.getName() + " | ₹" + product.getCost());
            total += product.getCost();
        }
        System.out.println("Total: ₹" + total);
    }

    public void showCheckout(double total) {
        System.out.println("Checkout complete. Amount paid: ₹" + total);
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
