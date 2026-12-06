import java.util.ArrayList;
import java.util.Scanner;

// Simple console program for a shared grocery list.
// Compile: javac Grocery.java
// Run:     java Grocery
public class Grocery {

    public static void main(String[] args) {
        ArrayList<String> items = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===Our Shared Grocery List ===");
            System.out.println("1. Add item");
            System.out.println("2. View items");
            System.out.println("3. Remove item");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Keep asking until the user types a number
            while (!sc.hasNextInt()) {
                sc.next();
                System.out.print("Please enter a number from 1 to 4: ");
            }
            choice = sc.nextInt();
            sc.nextLine(); // clear the leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Item name: ");
                    String item = sc.nextLine().trim();
                    if (item.isEmpty()) {
                        System.out.println("Item name cannot be empty.");
                    } else {
                        items.add(item);
                        System.out.println(item + " added.");
                    }
                    break;

                case 2:
                    if (items.isEmpty()) {
                        System.out.println("The list is empty.");
                    } else {
                        for (int i = 0; i < items.size(); i++) {
                            System.out.println((i + 1) + ". " + items.get(i));
                        }
                    }
                    break;

                case 3:
                    if (items.isEmpty()) {
                        System.out.println("Nothing to remove.");
                    } else {
                        System.out.print("Item number to remove: ");
                        int num = sc.nextInt();
                        sc.nextLine();
                        if (num >= 1 && num <= items.size()) {
                            String removed = items.remove(num - 1);
                            System.out.println(removed + " removed.");
                        } else {
                            System.out.println("Invalid number.");
                        }
                    }
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
