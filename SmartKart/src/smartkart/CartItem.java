package smartkart;

import java.util.ArrayList;

/**
 * Represents an item stored inside the SmartKart shopping cart.
 * 
 * Each CartItem object stores a reference to a Product and the quantity
 * of that product currently in the cart. The class also provides helper
 * methods for calculating subtotal, tax, and total price values.
 * 
 * Static utility methods are included to manage cart behavior such as
 * adding items, removing items, and displaying the contents of the cart.
 * 
 * @author Dax Morin
 * @author Devin O'Brien
 */
public class CartItem {

    private Product product;
    private int quantity;

    /**
     * Constructs a CartItem with the specified product and quantity.
     *
     * @param product the product being added to the cart
     * @param quantity the number of units of the product
     * 
     * @author Dax Morin
     */
    public CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    /**
     * Retrieves the product stored in this cart item.
     *
     * @return the product object associated with the cart item
     * 
     * @author Devin O'Brien
     */
    public Product getProduct() {
        return product;
    }

    /**
     * Retrieves the quantity of the product currently in the cart.
     *
     * @return the quantity value
     * 
     * @author Dax Morin
     */
    public int getQuantity() {
        return quantity;
    }

    /**
     * Increases the quantity of the product stored in the cart item.
     *
     * @param amount the quantity to add
     * 
     * @author Devin O'Brien
     */
    public void addQuantity(int amount) {
        quantity += amount;
    }

    /**
     * Decreases the quantity of the product stored in the cart item.
     *
     * @param amount the quantity to remove
     * 
     * @author Dax Morin
     */
    public void removeQuantity(int amount) {
        quantity -= amount;
    }

    /**
     * Calculates the subtotal price of this cart item before tax.
     *
     * @return subtotal cost based on product price and quantity
     * 
     * @author Devin O'Brien
     */
    public double getSubtotal() {
        return product.price() * quantity;
    }

    /**
     * Calculates the tax applied to this cart item using
     * the product's tax calculation method.
     *
     * @return the tax amount for this item
     * 
     * @author Dax Morin
     */
    public double getTax() {
        return product.calculateTax(quantity);
    }

    /**
     * Calculates the total cost of the cart item including tax.
     *
     * @return total cost including subtotal and tax
     * 
     * @author Devin O'Brien
     */
    public double getTotal() {
        return getSubtotal() + getTax();
    }

    /**
     * Prints a formatted summary of the cart item.
     * 
     * This method displays the product name, quantity,
     * subtotal price, tax amount, and total cost for
     * the item in the cart.
     * 
     * @author Dax Morin
     */
    public void printCartItem() {
    	System.out.println(
    	        product.getName() + " x" + quantity +
    	        " | Subtotal: $" + String.format("%.2f", getSubtotal()) +
    	        " | Tax: $" + String.format("%.2f", getTax()) +
    	        " | Total: $" + String.format("%.2f", getTotal()));
    	}

    /**
     * Adds a product to the cart.
     * 
     * If the product already exists in the cart, the quantity
     * of the existing CartItem will be increased instead of
     * adding a duplicate entry.
     *
     * The method also verifies that the requested quantity is valid
     * and that enough stock is available before completing the action.
     *
     * @param cart the cart list storing CartItem objects
     * @param product the product being added to the cart
     * @param quantity the quantity to add
     * 
     * @author Devin O'Brien
     */
    public static void addToCart(ArrayList<CartItem> cart, Product product, int quantity) {
        
    	if (quantity <= 0) {
    	    System.out.println("Error: Quantity must be greater than 0.");
    	    return;
    	}
    	
    	if (!product.purchase(quantity)) {
        	        System.out.println("Error: Not enough stock available.");
        	        return;
    	}
        	  	
        	for (CartItem item : cart) {
            if (item.getProduct().getProductId().equals(product.getProductId())) {
                item.addQuantity(quantity);
                return;
            }
        }
        cart.add(new CartItem(product, quantity));
    }

    /**
     * Removes a quantity of a product from the cart.
     * 
     * If the quantity removed equals or exceeds the amount
     * currently stored in the cart item, the item will be
     * removed completely from the cart.
     *
     * The removed quantity is also returned to store inventory.
     *
     * @param cart the cart list
     * @param productId the identifier of the product to remove
     * @param quantity the amount to remove
     * 
     * @author Dax Morin
     */
    public static void removeFromCart(ArrayList<CartItem> cart, String productId, int quantity) {
    	 if (quantity <= 0) {
    	        System.out.println("Quantity must be greater than 0.");
    	        return;
    	    }

    	
    	for (int i = 0; i < cart.size(); i++) {
            CartItem item = cart.get(i);

            if (item.getProduct().getProductId().equals(productId)) {
            	
            	if (quantity > item.getQuantity()) {
            	    System.out.println("You cannot remove more than what is in the cart.");
            	    return;
            	}
            	
            	item.getProduct().restock(quantity);
                if (item.getQuantity() <= quantity) {
                    cart.remove(i);
                } else {
                    item.removeQuantity(quantity);
                }
                return;
            }
        }

        System.out.println("Item not found in cart.");
    }

    /**
     * Displays all items currently stored in the cart.
     * 
     * This method prints each cart item and calculates
     * the overall total cost for the entire cart.
     *
     * @param cart the cart list
     * 
     * @author Devin O'Brien
     */
    public static void viewCart(ArrayList<CartItem> cart) {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        double grandTotal = 0;

        for (CartItem item : cart) {
            item.printCartItem();
            grandTotal += item.getTotal();
        }

        //rounding printf statement for cleaner look and realistic money value
        System.out.printf("Grand Total: $%.2f\n", grandTotal);
    }
}