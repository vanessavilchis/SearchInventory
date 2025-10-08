package com.pluralsight;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class StoreApp {
    public static void main(String[] args) {
        System.out.println("---Welcome to Super Duper's Product Inventory System---\n");
        run();
    }

    public static void run() {
        while(true) {
            menu();
            menuSelector();
        }
    }
    public static void menu() {
        System.out.println("What do you want to do?\n" +
                "  1- List all products\n" +
                "  2- Lookup a product by its id\n" +
                "  3- Find all products within a price range\n" +
                "  4- Add a new product\n" +
                "  5- Quit the application\n");
    }

    public static void menuSelector() {
        ArrayList<Product> inventory = getInventory();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int option = scanner.nextInt();
        scanner.nextLine();

        switch (option) {
            case 1:
                System.out.println();
                viewAll(inventory);
                break;
            case 2:
                System.out.print("Enter product ID: ");
                int id = scanner.nextInt();
                scanner.nextLine();
                searchProductByID(inventory, id);
                break;
            case 3:
                System.out.print("Enter minimum price: $");
                float minPrice = scanner.nextFloat();
                System.out.print("Enter maximum price: $");
                float maxPrice = scanner.nextFloat();
                scanner.nextLine();
                searchProductByPriceRange(inventory, minPrice, maxPrice);
                break;
            case 4:
                addProduct(inventory);
                break;
            case 5:
                scanner.close();
                System.exit(0);
                break;
            default:
                System.out.println("Incorrect option entered, try again");
        }

        System.out.println("\nPress ENTER to continue...\n");
        scanner.nextLine();

    }

    public static ArrayList<Product> getInventory() {
        ArrayList<Product> inventory = new ArrayList<Product>();
        try {
            BufferedReader bufReader = new BufferedReader(new FileReader("src/main/resources/inventory.csv"));

            String input;

            while((input = bufReader.readLine()) != null) {
                String[] tokens = input.split("\\|");

                int id = Integer.parseInt(tokens[0]);
                String name = tokens[1];
                float price = Float.parseFloat(tokens[2]);

                inventory.add(new Product(id, name, price));
            }

            bufReader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return inventory;
    }

    public static void viewAll(ArrayList<Product> inventory) {
        for (Product inventoryItem : inventory) {
            displayProduct(inventoryItem);
        }
    }

    public static void displayProduct(Product p) {
        System.out.printf("Product: %d\n  Name: %s\n  Price: $%.2f\n\n", p.getId(), p.getName(), p.getPrice());
    }
}