package smartkart;
/**
 * @author Devin O'Brien
 * Rules: 
 * Electronics return window 15
 * 10 percent fee on open box
 * 
 * Clothing Return window: 30 days
 * If condition = "Worn" → no refund
 * 
 * Grocery does not implement
 */
public interface Returnable {
	
	boolean isEligibleForReturn(int daysSincePurchase);
	double processRefund(int quantity, String condition);
	String generateReturnLabel(String customerName, String address);


}
