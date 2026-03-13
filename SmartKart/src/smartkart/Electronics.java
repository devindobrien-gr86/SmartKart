package smartkart;

/**
 * Represents electronic products in the SmartKart system.
 * 
 * This class extends the Product class and implements the Returnable
 * interface. Electronics include an additional attribute representing
 * the product brand and apply a fixed tax rate of 15%.
 * 
 * Electronics may be returned within 15 days of purchase. Refunds may
 * be adjusted depending on the condition of the returned item.
 * 
 * @author Devin O'Brien
 */
public class Electronics extends Product implements Returnable {
	
	 protected String brand;
	 protected static final double electronicTax = 0.15; // 15% tax on electronics

	/**
	 * Constructs an Electronics product with identifying details and brand.
	 *
	 * @param productId the unique identifier assigned to the product
	 * @param name the name of the electronic product
	 * @param price the price of the electronic item
	 * @param quantity the quantity currently available in inventory
	 * @param brand the manufacturer or brand of the electronic product
	 * 
	 * @author Devin O'Brien
	 */
	public Electronics(String productId, String name, double price, int quantity, String brand) {
		super(productId, name, price, quantity);
		this.brand=brand;
		
	}

	/**
	 * Calculates the tax applied to a purchase of electronics.
	 *
	 * Electronics are taxed at a fixed rate of 15% of the total
	 * purchase price.
	 *
	 * @param quantity the number of electronic items being purchased
	 * @return the total calculated tax for the purchase
	 * 
	 * @author Devin O'Brien
	 */
	@Override
    public double calculateTax(int quantity) {
        double totalPrice = price() * quantity;
        
        double tax = totalPrice * electronicTax;
        
        return tax;
        
	}
	
	 /**
     * Retrieves the tax amount applied to a single electronic item.
     *
     * @return the tax value based on the electronic tax rate
     * 
     * @author Devin O'Brien
     */
    public double getTax() {
        return price * electronicTax;
    }

	/**
	 * Determines if the electronic item is eligible for return.
	 *
	 * Electronics can only be returned within 15 days of purchase.
	 *
	 * @param daysSincePurchase the number of days since the item was purchased
	 * @return true if the item is eligible for return, otherwise false
	 * 
	 * @author Devin O'Brien
	 */
	@Override
	public boolean isEligibleForReturn(int daysSincePurchase) {
		if(daysSincePurchase <= 15) {
			return true;
		}
		return false;
	}

	/**
	 * Processes a refund for returned electronics.
	 *
	 * If the item condition is "Open Box", the refund is reduced
	 * to 90% of the original purchase price. Otherwise the full
	 * purchase price is refunded.
	 *
	 * @param quantity the quantity of items being returned
	 * @param condition the condition of the returned item
	 * @return the calculated refund amount
	 * 
	 * @author Devin O'Brien
	 */
	@Override
	public double processRefund(int quantity, String condition) {
		double totalRefund = price() * quantity;
		
		if (condition.equalsIgnoreCase("Open Box")) {
			return totalRefund * .90;
			
		}
		return totalRefund;
	}
	
	/**
	 * Generates a return label for the customer.
	 *
	 * The label includes customer information and the product
	 * details needed for the return process.
	 *
	 * @param customerName the name of the customer returning the item
	 * @param address the customer's return address
	 * @return a formatted return label string
	 * 
	 * @author Devin O'Brien
	 */
	public String generateReturnLabel(String customerName, String address) {
		return "Return Label" + "\n" + "Customer: " + customerName + "\n" + "Address: " + address + "\n" +
				"Product: " + getName() + "\n" + "Product Id: " + getProductId();
		
	}
	
	/**
	 * Retrieves the brand of the electronic product.
	 *
	 * @return the product brand
	 * 
	 * @author Devin O'Brien
	 */
	public String getBrand() {
		return brand;
	}
	
	/**
	 * Displays electronic product information including brand.
	 * 
	 * This method first prints the common product information
	 * from the parent class and then displays the brand.
	 * 
	 * @author Devin O'Brien
	 */
	public void printDisplay() {
		super.printDisplay();
		System.out.println("Brand: " + brand);
	}
	
}