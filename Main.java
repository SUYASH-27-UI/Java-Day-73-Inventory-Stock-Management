import java.util.ArrayList;
import java.util.Scanner;

class Product {
    int id;
    String name;
    int quantity;
    double price;

    Product(int id, String name, int quantity, double price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    void display() {
        System.out.println(
            id + " | " + name + " | " +
            quantity + " | Rs. " + price
        );
    }
}

public class Main {

    static ArrayList<Product> products = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static int nextId = 101;

    static Product findProduct(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }

        return null;
    }

    static void addProduct() {
        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        if (quantity < 0 || price < 0) {
            System.out.println("Invalid quantity or price!");
            return;
        }

        Product p = new Product(
            nextId, name, quantity, price
        );

        products.add(p);

        System.out.println("Product added successfully!");
        System.out.println("Product ID: " + nextId);

        nextId++;
    }

    static void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\nID | Name | Quantity | Price");

        for (Product p : products) {
            p.display();
        }
    }

    static void sellProduct() {
        System.out.print("Enter product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter quantity to sell: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
        }
        else if (quantity <= 0) {
            System.out.println("Invalid quantity!");
        }
        else if (quantity > p.quantity) {
            System.out.println("Insufficient stock!");
        }
        else {
            p.quantity -= quantity;

            double amount = quantity * p.price;

            System.out.println("Sale completed!");
            System.out.println("Total Amount: Rs. " + amount);
            System.out.println("Remaining Stock: " + p.quantity);
        }
    }

    static void restockProduct() {
        System.out.print("Enter product ID: ");
        int id = sc.nextInt();

        System.out.print("Enter quantity to add: ");
        int quantity = sc.nextInt();
        sc.nextLine();

        Product p = findProduct(id);

        if (p == null) {
            System.out.println("Product not found!");
        }
        else if (quantity <= 0) {
            System.out.println("Invalid quantity!");
        }
        else {
            p.quantity += quantity;
            System.out.println("Stock updated successfully!");
        }
    }

    static void inventoryReport() {
        double totalValue = 0;
        int totalQuantity = 0;

        for (Product p : products) {
            totalValue += p.quantity * p.price;
            totalQuantity += p.quantity;
        }

        System.out.println("\n===== INVENTORY REPORT =====");
        System.out.println("Total Products: " + products.size());
        System.out.println("Total Stock Units: " + totalQuantity);
        System.out.printf("Inventory Value: Rs. %.2f%n", totalValue);
    }

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== INVENTORY MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Sell Product");
            System.out.println("4. Restock Product");
            System.out.println("5. Inventory Report");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addProduct();
                    break;

                case 2:
                    viewProducts();
                    break;

                case 3:
                    sellProduct();
                    break;

                case 4:
                    restockProduct();
                    break;

                case 5:
                    inventoryReport();
                    break;

                case 6:
                    System.out.println("Exiting System...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
