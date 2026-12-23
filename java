import java.util.ArrayList;
import java.util.Scanner;
 
public class Ecommerce {
 
    static ArrayList<String> cart = new ArrayList<>();
    static double total = 0;
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Welcome to My E-Commerce Store!");
 
        while (true) {
 
            System.out.println("\n===== PRODUCTS =====");
            System.out.println("1. Laptop - Rs.45000");
            System.out.println("2. Mobile - Rs.20000");
            System.out.println("3. Headphones - Rs.1500");
            System.out.println("4. Shoes - Rs.2500");
            System.out.println("5. View Cart");
            System.out.println("6. Checkout");
 
            System.out.print("Enter your choice: ");
 
            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
                continue;
            }
 
            int choice = sc.nextInt();
 
            switch (choice) {
 
                case 1:
                    addToCart("Laptop", 45000);
                    break;
 
                case 2:
                    addToCart("Mobile", 20000);
                    break;
 
                case 3:
                    addToCart("Headphones", 1500);
                    break;
 
                case 4:
                    addToCart("Shoes", 2500);
                    break;
 
                case 5:
                    viewCart();
                    break;
 
                case 6:
                    System.out.println("\n===== CHECKOUT =====");
                    viewCart();
                    System.out.println("Thank you for shopping!");
                    sc.close();
                    return;
 
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
 
    // Add product to cart
    public static void addToCart(String product, double price) {
 
        cart.add(product);
        total += price;
 
        System.out.println(product + " added to cart!");
    }
 
    // View shopping cart
    public static void viewCart() {
 
        System.out.println("\n===== YOUR CART =====");
 
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
        } else {
            for (String item : cart) {
                System.out.println(item);
            }
        }
 
        System.out.println("Total Amount: Rs." + total);
    }
}

