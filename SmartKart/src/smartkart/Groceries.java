package smartkart;
import java.time.LocalDate;

/**
 * Represents grocery products in the SmartKart system.
 * 
 * This class extends the Product class and introduces functionality
 * specific to grocery items. Groceries include an expiration date
 * which determines whether the item is still valid for sale.
 * 
 * Grocery products do not have sales tax applied.
 * 
 * @author Dax Morin
 * @author Devin O'Brien
 */
public class Groceries extends Product {

	protected LocalDate expirationDate;
	
	/**
	 * Constructs a Groceries object with the provided product details
	 * and expiration date.
	 * 
	 * This constructor initializes the base Product attributes through
	 * the superclass constructor and stores the expiration date specific
	 * to grocery items.
	 *
	 * @param productId the unique identifier for the grocery product
	 * @param name the name of the grocery item
	 * @param price the price of the grocery item
	 * @param quantity the quantity currently available in inventory
	 * @param expirationDate the date when the product expires
	 * 
	 * @author Dax Morin
	 */
	public Groceries(String productId, String name, double price, int quantity,
            LocalDate expirationDate) {
			super(productId, name, price, quantity);
			this.expirationDate = expirationDate;
	}

/**
 * Determines whether the grocery item has expired.
 * 
 * This method compares the current system date with the stored
 * expiration date to determine if the product is no longer valid
 * for sale.
 *
 * @return true if the current date is after the expiration date,
 *         false otherwise
 * 
 * @author Devin O'Brien
 */
public boolean isExpired() {
    return LocalDate.now().isAfter(expirationDate);
}

@Override
/**
 * Calculates the tax for grocery items.
 * 
 * Groceries in this system are not taxed, so this method
 * always returns zero regardless of purchase quantity.
 *
 * @param quantity the number of grocery items being purchased
 * @return 0 since groceries have no sales tax
 * 
 * @author Dax Morin
 */
public double calculateTax(int quantity) {
	return 0;
}

/**
 * Retrieves the expiration date of the grocery item.
 *
 * @return the expiration date associated with the product
 * 
 * @author Devin O'Brien
 */
public LocalDate getExpirationDate() {
    return expirationDate;
}

/**
 * Displays the grocery product information including
 * the expiration date.
 * 
 * This method first prints the standard product information
 * using the parent class method, then prints the expiration
 * date specific to grocery items.
 * 
 * @author Dax Morin
 */
public void printDisplay() {
    super.printDisplay();
    System.out.println("Expiration Date: " + expirationDate);
		}
	
	}