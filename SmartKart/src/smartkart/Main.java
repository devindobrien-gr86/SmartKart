package smartkart;

import java.util.Scanner;

/**
 * Main driver class for the SmartKart application.
 * 
 * This class contains the program entry point and manages the
 * user interface for interacting with the store system.
 * It allows users to browse inventory, manage their shopping
 * cart, checkout purchases, and process product returns.
 * 
 * The program runs in a loop displaying a menu and performing
 * operations based on user input until the user chooses to exit.
 * 
 * @author Dax Morin
 * @author Devin O'Brien
 */
public class Main {

    /**
     * Displays the main SmartKart menu options to the user.
     * 
     * This menu provides the list of available actions a user
     * can perform within the store system.
     * 
     * @author Dax Morin
     */
    public static void printMenu() {
        System.out.println("\n====== SmartKart Menu ======");
        System.out.println("1. Display Inventory");
        System.out.println("2. Add to Cart");
        System.out.println("3. View Cart");
        System.out.println("4. Remove from Cart");
        System.out.println("5. Checkout");
        System.out.println("6. Return Kiosk");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
    }

    /**
     * Prints a message when the user enters an invalid menu option.
     * 
     * This method helps keep menu handling clean by centralizing
     * the invalid input message.
     * 
     * @author Devin O'Brien
     */
    public static void printInvalidChoice() {
        System.out.println("Invalid choice. Please try again.");
    }

    /**
     * Program entry point for the SmartKart application.
     * 
     * Initializes the store system, loads the inventory file,
     * and begins the main interactive menu loop allowing users
     * to perform store operations.
     *
     * @param args command line arguments (not used in this program)
     * 
     * @author Dax Morin
     */
    public static void main(String[] args) {

        Scanner scnr = new Scanner(System.in);
        StoreManager store = new StoreManager();

        //Change inventory File to match TSV file downloaded into current user
        store.loadInventoryFromFile("C:\\Users\\obrie\\Downloads\\Store_Inventory_New.tsv");
        

        //needed boolean so the user can run through the program till wanted exit
        boolean running = true;
        
        int choice;

        while (running) {

            printMenu();
            
			/*
			 * //Needed method to prevent crashing //If you do scnr.nexInt and they mistype
			 * on the menu //it will crash this allows for a mistake to be sent to defualt
			 * choice not crash
			 */
            String input = scnr.nextLine();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                printInvalidChoice();
                continue;
            }

            switch (choice) {

                case 1:
                    store.displayInventory();
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    String addId = scnr.nextLine();
                    
                    Product product = findProduct(store, addId);
                    
                    if(product==null) {
                    	System.out.println("Make sure you enter the right Product ID Case sensitivity matters, "
                    			+ "\n" + "check the inventory list for exact produt Id's");
                    	break;
                     }
                    
                 // check expiration only if it is groceries
                    if (product instanceof Groceries && ((Groceries) product).isExpired()) {
                        System.out.println("This item is expired and cannot be added to the cart. We will fix this right away.");
                        break;
                    	
                    }

                    System.out.print("Enter Quantity: ");
                    int addQty = scnr.nextInt();
                    scnr.nextLine();
                    

                    CartItem.addToCart(store.cart, product, addQty);
                    break;

                case 3:
                    CartItem.viewCart(store.cart);
                    break;

                case 4:
                    System.out.print("Enter Product ID to remove: ");
                    String removeId = scnr.nextLine();

                    System.out.print("Enter Quantity to remove: ");
                    int removeQty = scnr.nextInt();
                    scnr.nextLine();

                    CartItem.removeFromCart(store.cart, removeId, removeQty);
                    break;

                case 5:
                    checkout(store);
                    break;

                case 6:
                	 store.returnItem(scnr);
                	 break;
                    
                case 7:
                    running = false;
                    System.out.println("Exiting program..." + "\n");
                    break;

                default:
                    printInvalidChoice();
            }
        }

        scnr.close();
    }

    /**
     * Searches the store inventory for a product with the given ID.
     * 
     * This helper method is used when a user attempts to add an item
     * to their cart. It ensures the product exists before allowing
     * the operation to continue.
     *
     * @param store the store manager containing the inventory list
     * @param productId the product identifier being searched for
     * @return the matching Product if found, otherwise null
     * 
     * @author Devin O'Brien
     */
    public static Product findProduct(StoreManager store, String productId) {
        for (Product p : store.inventory) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }
    
        return null;
    }

    /**
     * Processes checkout for all items currently in the cart.
     * 
     * This method calculates the subtotal, total tax, and final total
     * for the purchase. It prints a formatted receipt showing each
     * item purchased along with quantity, price, and tax.
     * 
     * After checkout is complete, the shopping cart is cleared.
     *
     * @param store the store manager containing the cart
     * 
     * @author Dax Morin
     */
    public static void checkout(StoreManager store) {

        double subtotal = 0;
        double totalTax = 0;

        System.out.println("Item   Qty    Price   Tax");
        System.out.println("--------------------------------");

        for (CartItem item : store.cart) {

            Product p = item.getProduct();
            int qty = item.getQuantity();

            double price = p.price() * qty;
            double tax = p.calculateTax(qty);

            subtotal += price;
            totalTax += tax;

            //String.format so that we can round decimal for clean outputs
            System.out.println(p.getName() + "\t" + qty + "\t$" + String.format("%.2f", price) + "\t$" + String.format("%.2f", tax));        }

        double total = subtotal + totalTax;

        System.out.println("--------------------------------");
        System.out.printf("Subtotal:   $%.2f\n", subtotal);
        System.out.printf("Total Tax:  $%.2f\n", totalTax);
        System.out.printf("Total:      $%.2f\n", total);
        
        store.cart.clear();
    }
 }