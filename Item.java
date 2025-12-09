
public class Item {
	private String name; 
	private double price;
	private String barcode;
	private int quantity;
	/**
	 * @param name
	 * @param price
	 * @param barcode
	 * @param quantity
	 */
	public Item(String name, double price, String barcode, int quantity) {
		this.name = name;
		this.price = price;
		this.barcode = barcode;
		this.quantity = quantity;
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
	 * @return the price
	 */
	public double getPrice() {
		return price;
	}
	/**
	 * @param price the price to set
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	/**
	 * @return the barcode
	 */
	public String getBarcode() {
		return barcode;
	}
	/**
	 * @param barcode the barcode to set
	 */
	public void setBarcode(String barcode) {
		this.barcode = barcode;
	}
	/**
	 * @return the quantity
	 */
	public int getQuantity() {
		return quantity;
	}
	/**
	 * @param quantity the quantity to set
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public void reduceQuantity(int amount) {
		quantity -= amount;
	}
}
