package smartkart;

/**
 * Abstract base class representing a general product in the SmartKart system.
 * 
 * This class defines the common properties and behaviors shared by all product
 * types in the store, such as product identification, pricing, inventory
 * quantity, and purchasing functionality. Specific product types such as
 * Electronics, Clothing, and Groceries extend this class and implement
 * additional behavior.
 * 
 * @author Dax Morin
 * @author Devin O'Brien
 */
public abstract class Product {
	
	protected String productId;
	protected String name;
	protected double price;
	protected int quantity;
	
	/**
	 * Constructs a Product with the provided identifying and inventory details.
	 * 
	 * Every product in the system contains these core attributes which are
	 * inherited by all child classes.
	 *
	 * @param productId the unique identifier assigned to the product
	 * @param name the name of the product
	 * @param price the base price of the product
	 * @param quantity the quantity of the product currently in inventory
	 * 
	 * @author Dax Morin
	 */
	public Product(String productId, String name, double price, int quantity) {
		this.productId=productId;
		this.name=name;
		this.price=price;
		this.quantity=quantity;
	}
	
	/**
	 * Calculates the tax amount for a given purchase quantity.
	 * 
	 * This method is implemented by subclasses because different
	 * product types may have different tax rules.
	 *
	 * @param quantity the number of items being purchased
	 * @return the total tax amount applied to the purchase
	 * 
	 * @author Devin O'Brien
	 */
	public abstract double calculateTax(int quantity);
		
	
	/**
	 * Attempts to purchase a specified amount of the product.
	 * 
	 * If sufficient quantity exists in inventory, the requested amount
	 * is deducted from the available quantity and the purchase succeeds.
	 *
	 * @param amount the number of items the customer wishes to purchase
	 * @return true if the purchase was successful, false if there was
	 *         insufficient inventory available
	 * 
	 * @author Dax Morin
	 */
	public boolean purchase (int amount) {
		
		if ( quantity>=amount) {
			quantity = quantity - amount;
			return true;
		}
		else {
		return false;
		}
	}
	
	/**
	 * Displays the product information in a readable format.
	 * 
	 * This method prints the product's identifying information,
	 * price, and current inventory quantity to the console.
	 * 
	 * @author Devin O'Brien
	 */
	public void printDisplay() {
		System.out.println("ProductID: " + productId);	
		System.out.println("Name: " + name);
		System.out.println("Price: " + price);
		System.out.println("Quantity: " + quantity);
		}
	
	
	/**
	 * Increases the quantity of the product currently in inventory.
	 * 
	 * This method is typically used when new stock arrives or when
	 * returned items are added back into inventory.
	 *
	 * @param amount the number of items being added to inventory
	 * 
	 * @author Dax Morin
	 */
	public void restock(int amount) {
		quantity = quantity + amount;
	}

	
	/**
	 * Retrieves the name of the product.
	 *
	 * @return the product name
	 * 
	 * @author Devin O'Brien
	 */
	public String getName() {
		return name;
	}

	/**
	 * Retrieves the unique product identifier.
	 *
	 * @return the product ID
	 * 
	 * @author Dax Morin
	 */
	public String getProductId() {
		return productId;
	}
	
	/**
	 * Retrieves the price of the product.
	 *
	 * @return the price value
	 * 
	 * @author Devin O'Brien
	 */
	public double price() {
		return price;
	}
	
	/**
	 * Retrieves the current inventory quantity.
	 *
	 * @return the number of items currently available
	 * 
	 * @author Dax Morin
	 */
	public int quantity() {
		return quantity;
	}
	
}