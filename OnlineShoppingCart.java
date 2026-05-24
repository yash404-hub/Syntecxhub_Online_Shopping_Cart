import java.util.*;
class Product {
    int id;
    String name;
    double price;
    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }
}
public class OnlineShoppingCart {
    static ArrayList<Product> products = new ArrayList<>();
    static HashMap<Integer, Integer> cart = new HashMap<>();
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        products.add(new Product(1, "Laptop", 55000));
        products.add(new Product(2, "Mouse", 500));
        products.add(new Product(3, "Keyboard", 1200));
        products.add(new Product(4, "Headphones", 1500));
        while (true) {
            System.out.println("\n===== Online Shopping Cart =====");
            System.out.println("1. View Products");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    viewProducts();
                    break;
                case 2:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    addToCart(id, qty);
                    break;
                case 3:
                    viewCart();
                    break;
                case 4:
                    calculateTotal();
                    break;
                case 5:
                    System.out.println("Thank you for shopping!");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
    static void viewProducts() {
        System.out.println("\nAvailable Products:");
        for (Product p : products) {
            System.out.println(p.id + ". " + p.name + " - ₹" + p.price);
        }
    }
    static void addToCart(int id, int qty) {
        for (Product p : products) {
            if (p.id == id) {
                cart.put(id, cart.getOrDefault(id, 0) + qty);
                System.out.println(p.name + " added to cart.");
                return;
            }
        }
        System.out.println("Product not found!");
    }
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("\nYour Cart:");
        for (int id : cart.keySet()) {
            Product p = getProductById(id);
            int qty = cart.get(id);
            System.out.println(p.name + " | Qty: " + qty + " | Price: ₹" + p.price);
        }
    }
    static void calculateTotal() {
        double total = 0;

        for (int id : cart.keySet()) {
            Product p = getProductById(id);
            int qty = cart.get(id);
            total += p.price * qty;
        }
        System.out.println("Total Price: ₹" + total);
    }
    static Product getProductById(int id) {
        for (Product p : products) {
            if (p.id == id) {
                return p;
            }
        }
        return null;
    }
}