public class Cart {
	private Item[] items;
	private int itemCount;
	private Item[] undoStack;
	private int top;

	/**
	 * @param capacity
	 */
	public Cart(int capacity) {
		this.items = new Item[capacity];
		this.itemCount = 0;
		this.undoStack = new Item[capacity];
		this.top = -1;
	}
	
	/**
	 * @return
	 */
	public boolean isEmpty() {
		return itemCount == 0;

	}
	
	/**
	 * @return
	 */
	public int getItemCount() {
		return itemCount;
	}
	
	/**
	 * @param index
	 * @return
	 */
	public Item getItemAt(int index) {
		return items[index];
	}
   
   /**
	 * @return
	 */
	public int size() { 
		return top + 1;

	}
	
	/**
	 * @return
	 */
	public Item pop() {
		if (top < 0) {
			System.out.println("Nothing to remove.");
			return null;
		}
		Item item = undoStack[top--]; 
		
		for(int i = itemCount - 1; i >= 0; i--) {
			if(items[i] == item) {
				
				for(int j = i; j < itemCount - 1; j++) {
					items[j] = items[j + 1];
				}
				
				items[itemCount - 1] = null;
				itemCount--;
				break;
			}
		}
		return item;
		
	}	
	
	/**
	 * 
	 */
	public void push(Item item) {
		if (itemCount >= items.length) {
			System.out.println("Cart full");
			return;
		}
		items[itemCount++] = item;
		if (top + 1 < undoStack.length) {
			undoStack[++top] = item;
		}
		
	}
	
	/**
	 * 
	 */
	public void insertionSort() {
		for (int i = 1; i < itemCount; i++) {
			Item key = items[i];
			int j = i - 1;
			while (j >= 0 && items[j].getPrice() > key.getPrice()) {
				items[j + 1] = items[j];
				j--;
			}
			items[j + 1] = key;
		}
	}

	/**
	 * @return
	 */
	public double calculateTotal() {
		double total = 0;
		for(int i = 0; i < itemCount; i++) 
			total += items[i].getPrice();
		return total;
	}
	
	/**
	 * 
	 */
	public void clearCart() {
		for(int i = 0; i < itemCount; i++) {
			items[i] = null;
		}
		itemCount = 0;
		top = -1;
		for (int i = 0; i < undoStack.length; i++) {
			undoStack[i] = null;
		}
	}
	
	
}
