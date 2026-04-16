import java.util.*;
public class Inventory {
    HashMap<Integer,Products> products = new HashMap<>();
     public void addProduct(Products p) {
        products.put(p.id, p);
        System.out.println("Product added successfully!");
    }
    public void updateQuantity(int id, int quantity) {
        if (products.containsKey(id)) {
            products.get(id).quantity = quantity;
            System.out.println("Quantity updated!");
        } else {
            System.out.println("Product not found!");
        }
    } 
    public void removeProduct(int id) {
        if (products.containsKey(id)) {
            products.remove(id);
            System.out.println("Product removed!");
        } else {
            System.out.println("Product not found!");
        }
    }
    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("Inventory is empty!");
            return;
        }

        for (Products p : products.values()) {
            p.display();
        }
    }

}
