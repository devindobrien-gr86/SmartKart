package smartkart;

/**
 * Represents clothing products in the SmartKart system.
 * 
 * This class extends the Product class and implements the
 * Returnable interface. Clothing items include additional
 * attributes such as size and material and have a fixed
 * tax rate of 5%.
 * 
 * Clothing items may be returned within 30 days of purchase
 * unless the item condition is listed as worn.
 * 
 * @author Dax Morin
 */
public class Clothing extends Product implements Returnable {

	 protected String size;
	 protected String material;
	 protected static final double clothingTax = 0.05; // 5% tax on clothes

	    /**
	     * Constructs a Clothing product with identifying information
	     * and clothing-specific attributes.
	     *
	     * @param productId the unique identifier of the clothing item
	     * @param name the name of the clothing product
	     * @param price the price of the clothing item
	     * @param quantity the quantity available in inventory
	     * @param size the size of the clothing item
	     * @param material the material the clothing item is made from
	     * 
	     * @author Dax Morin
	     */
	 public Clothing(String productId, String name, double price, int quantity,
             String size, String material) {

		 super(productId, name, price, quantity);

		 this.size = size;
		 this.material = material;
	 }

	    /**
	     * Retrieves the tax amount applied to a single clothing item.
	     *
	     * @return the tax amount calculated using the clothing tax rate
	     * 
	     * @author Dax Morin
	     */
	    public double getTax() {
	        return price * clothingTax;
	    }

	    /**
	     * Determines whether a clothing item is still eligible for return.
	     *
	     * Clothing items can only be returned within 30 days of purchase.
	     *
	     * @param daysSincePurchase number of days since the item was purchased
	     * @return true if the return is allowed, false otherwise
	     * 
	     * @author Dax Morin
	     */
	    @Override
		public boolean isEligibleForReturn(int daysSincePurchase) {
			if(daysSincePurchase <= 30) {
				return true;
			}
			return false;
	    }
	    
	    /**
	     * Processes the refund amount for a returned clothing item.
	     *
	     * If the item condition is listed as "Worn", no refund is issued.
	     * Otherwise the customer receives the full purchase price.
	     *
	     * @param quantity the quantity being returned
	     * @param condition the condition of the returned item
	     * @return the calculated refund amount
	     * 
	     * @author Dax Morin
	     */
	    @Override
	    public double processRefund(int quantity, String condition) {
	    	double totalPrice = price() * quantity;
			
			if(condition.equals ("Worn")) {
				return 0;
			}
			return totalPrice;
		}
	    
	    /**
	     * Generates a return shipping label for the customer.
	     *
	     * The label includes the customer's name, address,
	     * and the product information being returned.
	     *
	     * @param customerName the name of the returning customer
	     * @param address the customer's return shipping address
	     * @return a formatted return label string
	     * 
	     * @author Dax Morin
	     */
	    @Override
	    public String generateReturnLabel(String customerName, String address) {
		return "Return Label" + "\n" + "Customer: " + customerName + "\n" + "Address: " + address + "\n" +
			"Product: " + getName() + "\n" + "Product Id: " + getProductId();
			
		}
	    
			
//TODO add method that prints tax
	    
		/**
		 * Calculates the total tax for a given quantity of clothing items.
		 *
		 * Clothing products are taxed at a fixed rate of 5%.
		 *
		 * @param quantity the number of items being purchased
		 * @return the total tax amount for the purchase
		 * 
		 * @author Dax Morin
		 */
		@Override
		public double calculateTax(int quantity) {
	        double totalPrice = price() * quantity;
	        
	        double tax = totalPrice * clothingTax;
	        
	        return tax;
		}
		
		/**
		 * Displays clothing product details including size and material.
		 * 
		 * This method first prints the common product information from
		 * the parent class and then prints clothing-specific attributes.
		 * 
		 * @author Dax Morin
		 */
		public void printDisplay() {
			super.printDisplay();
			System.out.println("Size: " + size);
			System.out.println("Material " + material);
			
		}
}