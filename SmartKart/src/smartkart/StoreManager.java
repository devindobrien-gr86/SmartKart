package smartkart;	
	import java.util.ArrayList;
	import java.io.File;
	import java.io.FileNotFoundException;
	import java.time.LocalDate;
	import java.util.Scanner;

	/**
	 * 
	 * 
	 * The {@code StoreManager} class is responsible for managing the inventory
	 * and shopping cart used by the SmartKart store system.
	 * 
	 *  This class maintains collections of all available products and the
	 * current user's cart items. It also provides functionality for:
	 * 
	 * 
	 * Loading inventory from a TSV (tab-separated values) file
	 * Adding products to the store inventory
	 * Displaying available inventory to the user
	 * Processing product returns
	 * 
	 * 
	 *  The inventory list stores all {@link Product} objects available in the
	 * store, while the cart list stores {@link CartItem} objects representing
	 * items selected by the user.
	 * @author Dax Morin
	 * @author Devin O'Brien
	 */
	public class StoreManager {

	    ArrayList<Product> inventory;
	    ArrayList<CartItem> cart;

	    /**
	     * @author Dax Morin
	     * 
	     * Constructs a new {@code StoreManager} object.
	     * 
	     *  This constructor initializes the inventory and cart collections
	     * as empty {@link ArrayList} objects so they are ready to store products
	     * and cart items during program execution.
	     */
	    public StoreManager() {
	        inventory = new ArrayList<>();
	        cart = new ArrayList<>();
	    }

	
	    /**
	     * @author Devin O'Brien
	     * 
	     * Adds a {@link Product} object to the store inventory.
	     * 
	     * This method is used to insert new products into the inventory list.
	     * It is commonly called when loading products from the inventory file
	     * or when manually adding products to the system.
	     *
	     * @param product the product object to be added to the store inventory
	     */
	    public void addProduct(Product product) {
	        inventory.add(product);
	    }


	    /**
	     * @author Dax Morin
	     * 
	     * Displays all products currently stored in the inventory.
	     * 
	     *  This method iterates through the {@code inventory} list and calls
	     * the {@code printDisplay()} method of each {@link Product} object.
	     * The display format depends on the specific implementation of the
	     * {@code printDisplay()} method in each product subclass.
	     */
	    public void displayInventory() {
	    	for (int i = 0; i < inventory.size(); i++) {
	            inventory.get(i).printDisplay();
	            System.out.println();
	        }
	    }
	           
	    
	    /**
	     * @author Dax Morin
	     * 
	     * Loads product data from a TSV (Tab-Separated Values) inventory file.
	     * 
	     *  This method reads a text file containing product information and
	     * parses each line using tab characters as delimiters. Each row of the
	     * file represents a product and includes fields such as product ID,
	     * product type, name, price, quantity, and additional attributes
	     * depending on the product category.
	     * 
	     *  The method determines which subclass of {@link Product} should be
	     * created by checking the product type field. It then constructs the
	     * appropriate object and adds it to the inventory using the
	     * {@link #addProduct(Product)} method.
	     * 
	     *  The method ignores case when checking the product type to ensure
	     * the program works correctly regardless of capitalization in the file.
	     *
	     *  Supported product types include:
	     * 
	     * Electronics
	     * Clothing
	     * Groceries
	     * 
	     *
	     * @param filename the path to the TSV file containing inventory data
	     */
	    public void loadInventoryFromFile(String filename) {

	        try {

	            File file = new File(filename);
	            Scanner scanner = new Scanner(file);

	            scanner.nextLine(); // skip header

	            while (scanner.hasNextLine()) {

	                String line = scanner.nextLine();
	                String[] parts = line.split("\t");

	                String productId = parts[0];
	                String type = parts[1];
	                String name = parts[2];
	                double price = Double.parseDouble(parts[3]);
	                int quantity = Integer.parseInt(parts[4]);

	                Product product = null;

	                if (type.equalsIgnoreCase("Electronics")) {
	                	
	                	String brand = parts[5];
	                
	                    product = new Electronics(productId, name, price, quantity, brand);

	                }
	                
	                else if (type.equalsIgnoreCase("Clothing")) {

	                    String size = parts[5];
	                    String material = parts[6];

	                    product = new Clothing(productId, name, price, quantity, size, material);

	                }

	                else if (type.equalsIgnoreCase("Groceries")) {

	                    LocalDate expirationDate = LocalDate.parse(parts[5]);

	                    product = new Groceries(productId, name, price, quantity, expirationDate);

	                }

	                if (product != null) {
	                    addProduct(product); // uses existing method
	                }

	            }

	            scanner.close();
	        }

	        catch (FileNotFoundException e) {
	            System.out.println("Error: Inventory file not found.");
	            System.exit(0);
	        }

	    }
	    
	    /**
	     * @author Devin O'Brien
	     * 
	     * Handles the return process for a product purchased by a customer.
	     * 
	     *  This method interacts with the user through a {@link Scanner} object
	     * to collect information required for processing a return. The method
	     * verifies that the product exists in the store inventory and checks
	     * whether the product supports returns by determining if it implements
	     * the {@link Returnable} interface.
	     * 
	     *  The return process includes several steps:
	     * 
	     * Prompting the user for a product ID
	     * Verifying that the product exists in inventory
	     * Confirming that the product is eligible for returns
	     * Checking the return window based on days since purchase
	     * Accepting the quantity being returned
	     * Determining the condition of the item
	     * Calculating a refund amount
	     * Restocking the returned items
	     * Generating and printing a return label
	     * 
	     * 
	     *  If the item condition is marked as {@code Worn}, the system still
	     * accepts the return but does not issue a refund.
	     *
	     * @param scnr the {@link Scanner} object used to collect user input
	     *             from the console
	     */
	    public void returnItem(Scanner scnr) {

	        System.out.print("Enter product ID: ");
	        String id = scnr.nextLine();

	        Product item = null;

	        // search inventory for the product
	        for (Product p : inventory) {
	            if (p.getProductId().equals(id)) {
	                item = p;
	                break;
	            }
	        }

	        if (item == null) {
	            System.out.println("Product not found.");
	            return;
	        }

	        // check if product is returnable
	        if (!(item instanceof Returnable)) {
	            System.out.println("Sorry, this item cannot be returned.");
	            return;
	        }

	        // cast product to Returnable
	        Returnable r = (Returnable) item;

	        System.out.print("Days since purchase: ");
	        int days = scnr.nextInt();

	        /**
	         * Checks if the item is still eligible for return based on the number
	         * of days since purchase. If the return window has expired, the process
	         * stops immediately and no further information is requested.
	         */
	        if (!r.isEligibleForReturn(days)) {
	            System.out.println("Return window has expired.");
	            scnr.nextLine(); // clears remaining input
	            return;
	        }

	        
	        System.out.print("Quantity to return: ");
	        int quantity = scnr.nextInt();
	        scnr.nextLine();
	        
	        if (quantity <= 0) {
	            System.out.println("Invalid return quantity.");
	            return;
	        }

	        System.out.print("Condition (New, Open Box, Worn): ");
	        String condition = scnr.nextLine();
	        if (condition.equalsIgnoreCase("Worn")) {
	            System.out.println("Sorry we can take it but not refund amount");
	           
	        }


	        // calculate refund (price only, no tax accounting for condition price taken off)
	        double refund = r.processRefund(quantity, condition);

	        // restock item
	        item.restock(quantity);

	        System.out.println("Return accepted.");
	        System.out.printf("Refund amount: $%.2f\n", refund);
	        
	        System.out.println("What is your name:");
	        String name = scnr.nextLine();
	        
	        System.out.println("What is your Address:");
	        String address = scnr.nextLine();

	        // print return label
	        System.out.println(r.generateReturnLabel(name, address));
	       
	     
	    }
	    
	    
	    

	}