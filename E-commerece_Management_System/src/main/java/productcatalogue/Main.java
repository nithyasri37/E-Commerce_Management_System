package productcatalogue;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ItemController controller = new ItemController();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                System.out.println("\n--- E-commerce Product Catalogue Menu ---");
                System.out.println("1. Create Product");
                System.out.println("2. Display Products");
                System.out.println("3. Update Product");
                System.out.println("4. Add to Cart");
                System.out.println("5. View Cart");
                System.out.println("6. Checkout");
                System.out.println("7. Exit");
                System.out.print("Enter your choice: ");

                String input = scanner.nextLine();
                int choice;
                try {
                    choice = Integer.parseInt(input.trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        controller.createItem(scanner);
                        break;
                    case 2:
                        controller.displayItems();
                        break;
                    case 3:
                        controller.updateItem(scanner);
                        break;
                    case 4:
                        controller.addToCart(scanner);
                        break;
                    case 5:
                        controller.viewCart();
                        break;
                    case 6:
                        controller.checkout();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Exiting application. Goodbye!");
                        break;
                    default:
                        System.out.println("Please enter a valid choice (1-7).");
                        break;
                }
            }
        } // scanner auto-closed
    }
}
