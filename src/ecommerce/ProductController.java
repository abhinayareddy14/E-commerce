package ecommerce;

import java.util.ArrayList;
import java.util.List;

public class ProductController {
    private final List<Product> products;
    private final List<Product> cart;
    private final ProductView view;

    public ProductController() {
        products = new ArrayList<>();
        cart = new ArrayList<>();
        view = new ProductView();
    }

    public void createProduct() {
        Product product = view.createProduct();
        products.add(product);
        view.showMessage("Product added successfully!");
    }

    public void displayProducts() {
        view.displayProducts(products);
    }

    public void updateProduct() {
        String id = view.getProductIdToUpdate();
        for (Product product : products) {
            if (product.getId().equals(id)) {
                view.updateProductDetails(product);
                view.showMessage("Product updated successfully!");
                return;
            }
        }
        view.showMessage("Product not found!");
    }

    public void addToCart() {
        String id = view.getProductIdToAddToCart();
        for (Product product : products) {
            if (product.getId().equals(id)) {
                cart.add(product);
                view.showMessage("Product added to cart.");
                return;
            }
        }
        view.showMessage("Product ID not found.");
    }

    public void viewCart() {
        view.showCart(cart);
    }

    public void checkout() {
        double total = 0;
        for (Product product : cart) {
            total += product.getCost();
        }
        view.showCheckout(total);
        cart.clear();
    }
}
