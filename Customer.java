
public class Customer {
	private String name;
	private Cart cart;
	/**
	 * @param name
	 * @param cart
	 */
	public Customer(String name) {
		this.name = name;
		this.cart = new Cart(20);
	}
	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @return the cart
	 */
	public Cart getCart() {
		return cart;
	}
	/**
	 * @param cart the cart to set
	 */
	public void setCart(Cart cart) {
		this.cart = cart;
	}
	
	public String toString() {
		return name;
	}
	
	
}
