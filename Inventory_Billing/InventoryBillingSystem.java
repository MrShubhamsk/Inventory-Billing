import java.util.ArrayList;
import java.util.Scanner;

class Item {
    private int id;
    private String name;
    private double price;
    private int stock;

    public Item(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public void setStock(int stock) { this.stock = stock; }

    public void display() {
        System.out.printf("%-8d %-20s Rs. %-10.2f %-8d%n", id, name, price, stock);
    }
}

public class InventoryBillingSystem {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArrayList<Item> inventory = new ArrayList<>();

    public static void main(String[] args) {
        // Sample items so the program can be tested immediately.
        inventory.add(new Item(101, "Notebook", 50.00, 20));
        inventory.add(new Item(102, "Pen", 10.00, 50));
        inventory.add(new Item(103, "Pencil", 5.00, 40));

        boolean running = true;
        while (running) {
            System.out.println("\n======= INVENTORY BILLING SYSTEM =======");
            System.out.println("1. View Inventory");
            System.out.println("2. Add New Item");
            System.out.println("3. Update Stock");
            System.out.println("4. Generate Customer Bill");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();
            switch (choice) {
                case 1: viewInventory(); break;
                case 2: addItem(); break;
                case 3: updateStock(); break;
                case 4: generateBill(); break;
                case 5:
                    running = false;
                    System.out.println("Thank you. Program closed.");
                    break;
                default:
                    System.out.println("Invalid choice. Select 1 to 5.");
            }
        }
        sc.close();
    }

    private static void viewInventory() {
        System.out.printf("%-8s %-20s %-14s %-8s%n", "ID", "ITEM", "PRICE", "STOCK");
        System.out.println("------------------------------------------------------");
        for (Item item : inventory) item.display();
    }

    private static void addItem() {
        System.out.print("Enter new item ID: ");
        int id = readInt();
        if (findItem(id) != null) {
            System.out.println("Item ID already exists.");
            return;
        }

        System.out.print("Enter item name: ");
        String name = readText();
        System.out.print("Enter item price: Rs. ");
        double price = readDouble();
        System.out.print("Enter opening stock quantity: ");
        int stock = readInt();

        if (price <= 0 || stock < 0) {
            System.out.println("Price must be positive and stock cannot be negative.");
            return;
        }

        inventory.add(new Item(id, name, price, stock));
        System.out.println("Item added successfully.");
    }

    private static void updateStock() {
        System.out.print("Enter item ID: ");
        int id = readInt();
        Item item = findItem(id);

        if (item == null) {
            System.out.println("Item not found.");
            return;
        }

        System.out.print("Enter new stock quantity: ");
        int stock = readInt();
        if (stock < 0) {
            System.out.println("Stock cannot be negative.");
        } else {
            item.setStock(stock);
            System.out.println("Stock updated successfully.");
        }
    }

    private static void generateBill() {
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return;
        }

        double total = 0;
        boolean addMore = true;
        System.out.println("\n----------- CUSTOMER BILL -----------");

        while (addMore) {
            viewInventory();
            System.out.print("Enter item ID to purchase (0 to finish): ");
            int id = readInt();

            if (id == 0) break;

            Item item = findItem(id);
            if (item == null) {
                System.out.println("Item not found.");
            } else {
                System.out.print("Enter quantity: ");
                int quantity = readInt();

                if (quantity <= 0) {
                    System.out.println("Quantity must be greater than zero.");
                } else if (quantity > item.getStock()) {
                    System.out.println("Not enough stock available.");
                } else {
                    double amount = item.getPrice() * quantity;
                    total += amount;
                    item.setStock(item.getStock() - quantity);
                    System.out.printf("%s x %d = Rs. %.2f%n", item.getName(), quantity, amount);
                    System.out.println("Item added to bill.");
                }
            }

            System.out.print("Add another item? (1 = Yes, 0 = No): ");
            addMore = (readInt() == 1);
        }

        System.out.println("-------------------------------------");
        System.out.printf("Total Amount: Rs. %.2f%n", total);
        System.out.println("Thank you for shopping!");
    }

    private static Item findItem(int id) {
        for (Item item : inventory) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    private static String readText() {
        while (true) {
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.print("Input cannot be empty. Try again: ");
        }
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid whole number: ");
            sc.next();
        }
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static double readDouble() {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }
        double value = sc.nextDouble();
        sc.nextLine();
        return value;
    }
}
