import java.util.Scanner;

public class main {

    // Fixed size arrays (inventory capacity: 100 items)
    static String[] id = new String[100];
    static String[] name = new String[100];
    static int[] quantity = new int[100];
    static double[] price = new double[100];
    static int itemCount = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            // User Interface (Menu)
            System.out.println("\n=== Simple Inventory Management System ===");
            System.out.println("1. Add Item");
            System.out.println("2. Display All Items");
            System.out.println("3. Update Item Quantity");
            System.out.println("4. Delete Item");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    addItem(sc);
                    break;
                case 2:
                    displayItems();
                    break;
                case 3:
                    updateQuantity(sc);
                    break;
                case 4:
                    deleteItem(sc);
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);

        sc.close();
    }

    // 1. Add Item
    public static void addItem(Scanner sc) {
        if (itemCount < 100) {
            System.out.print("Enter Item ID: ");
            id[itemCount] = sc.nextLine();
            System.out.print("Enter Item Name: ");
            name[itemCount] = sc.nextLine();
            System.out.print("Enter Quantity: ");
            quantity[itemCount] = sc.nextInt();
            System.out.print("Enter Price: ");
            price[itemCount] = sc.nextDouble();
            itemCount++;
            System.out.println("Item added successfully!");
        } else {
            System.out.println("Inventory is full! Cannot add more items.");
        }
    }

    // 2. Display Items
    public static void displayItems() {
        if (itemCount == 0) {
            System.out.println("Inventory is empty.");
        } else {
            System.out.println("\nID\tName\tQuantity\tPrice");
            for (int i = 0; i < itemCount; i++) {
                System.out.println(id[i] + "\t" + name[i] + "\t" + quantity[i] + "\t\t" + price[i]);
            }
        }
    }

    // 3. Update Quantity
    public static void updateQuantity(Scanner sc) {
        System.out.print("Enter Item ID to update quantity: ");
        String itemId = sc.nextLine();
        for (int i = 0; i < itemCount; i++) {
            if (id[i].equals(itemId)) {
                System.out.print("Enter new quantity: ");
                quantity[i] = sc.nextInt();
                System.out.println("Quantity updated successfully!");
                return;
            }
        }
        System.out.println("Item not found.");
    }

    // 4. Delete Item
    public static void deleteItem(Scanner sc) {
        System.out.print("Enter Item ID to delete: ");
        String itemId = sc.nextLine();
        for (int i = 0; i < itemCount; i++) {
            if (id[i].equals(itemId)) {
                for (int j = i; j < itemCount - 1; j++) {
                    id[j] = id[j + 1];
                    name[j] = name[j + 1];
                    quantity[j] = quantity[j + 1];
                    price[j] = price[j + 1];
                }
                itemCount--;
                System.out.println("Item deleted successfully!");
                return;
            }
        }
        System.out.println("Item not found.");
    }
}
