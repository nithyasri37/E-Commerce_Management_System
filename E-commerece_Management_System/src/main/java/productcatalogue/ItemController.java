package productcatalogue;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ItemController {
    private final List<Item> products = new ArrayList<>();
    private final List<Item> cart = new ArrayList<>();

    // Create a product (reads from Scanner)
    public void createItem(Scanner scanner) {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter price: ");
        double price = readDouble(scanner);
        System.out.print("Enter quantity: ");
        int qty = readInt(scanner);
        Item item = new Item(name, price, qty);
        products.add(item);
        System.out.println("Product created: " + item);
    }

    public void displayItems() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        System.out.println("\nAvailable Products:");
        products.forEach(System.out::println);
    }

    public void updateItem(Scanner scanner) {
        displayItems();
        if (products.isEmpty()) return;
        System.out.print("Enter product ID to update: ");
        int id = readInt(scanner);
        Optional<Item> opt = products.stream().filter(p -> p.getId() == id).findFirst();
        if (opt.isEmpty()) {
            System.out.println("Product not found.");
            return;
        }
        Item item = opt.get();
        System.out.print("New name (leave blank to keep '" + item.getName() + "'): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) item.setName(name);
        System.out.print("New price (-1 to keep " + item.getPrice() + "): ");
        double price = readDoubleAllowNeg(scanner);
        if (price >= 0) item.setPrice(price);
        System.out.print("New quantity (-1 to keep " + item.getQuantity() + "): ");
        int qty = readIntAllowNeg(scanner);
        if (qty >= 0) item.setQuantity(qty);
        System.out.println("Updated: " + item);
    }

    public void addToCart(Scanner scanner) {
        displayItems();
        if (products.isEmpty()) return;
        System.out.print("Enter product ID to add to cart: ");
        int id = readInt(scanner);
        Optional<Item> opt = products.stream().filter(p -> p.getId() == id).findFirst();
        if (opt.isEmpty()) {
            System.out.println("Product not found.");
            return;
        }
        Item p = opt.get();
        if (p.getQuantity() <= 0) {
            System.out.println("Product out of stock.");
            return;
        }
        // for simplicity add one qty to cart
        cart.add(new Item(p.getName(), p.getPrice(), 1));
        p.setQuantity(p.getQuantity() - 1);
        System.out.println("Added to cart: " + p.getName());
    }

    public void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }
        System.out.println("\nCart contents:");
        double total = 0;
        for (Item i : cart) {
            System.out.println(i);
            total += i.getPrice() * i.getQuantity();
        }
        System.out.printf("Total: %.2f%n", total);
    }

    public void checkout() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty. Add items before checkout.");
            return;
        }
        double total = cart.stream().mapToDouble(i -> i.getPrice() * i.getQuantity()).sum();
        System.out.printf("Checking out. Total amount: %.2f%n", total);
        cart.clear();
        System.out.println("Thank you for your purchase!");
    }

    // Helper input routines
    private double readDouble(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try { return Double.parseDouble(line); }
            catch (NumberFormatException e) { System.out.print("Invalid number. Try again: "); }
        }
    }

    private int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.print("Invalid integer. Try again: "); }
        }
    }

    private double readDoubleAllowNeg(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) return -1;
            try { return Double.parseDouble(line); }
            catch (NumberFormatException e) { System.out.print("Invalid number. Try again: "); }
        }
    }

    private int readIntAllowNeg(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) return -1;
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.print("Invalid integer. Try again: "); }
        }
    }
}
