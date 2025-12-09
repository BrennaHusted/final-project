import java.io.*;
import javax.swing.*;
public class GroceryStoreGui extends JFrame {
	private CheckoutQueue queue;
	private Cart cart;
	private Customer currentCustomer;;
	private JTextArea cartDisplay;
	private JTextArea queueDisplay;
	
	public GroceryStoreGui (Customer customer) {
		this.cart = customer.getCart();
		this.queue = new CheckoutQueue();
		queue.enqueue(customer);
		
		setTitle("Grocery Store");
		setLayout(new BoxLayout(getContentPane(), BoxLayout.X_AXIS));
		
		cartDisplay = new JTextArea(10, 30);
		cartDisplay.setEditable(false);
		add(new JScrollPane(cartDisplay));
		
		queueDisplay = new JTextArea(5, 30);
		queueDisplay.setEditable(false);
		add(new JScrollPane(queueDisplay));
		
		setSize(1020, 500);
		
		JButton addCustomerButton = new JButton("ADD CUSTOMER");
		add(addCustomerButton);
		
		JPanel buttons = new JPanel();
		JButton addbutton = new JButton("ADD ITEM");
		JButton undobutton = new JButton("UNDO");
		JButton sortbutton = new JButton("SORT");
		JButton checkoutbutton = new JButton("CHECKOUT");
		
		addbutton.setBounds(100, 100, 150, 40);
		undobutton.setBounds(250, 100, 150, 40);
		sortbutton.setBounds(100, 250, 150, 40);
		checkoutbutton.setBounds(250, 250, 150, 40);

		buttons.add(addbutton);
		buttons.add(undobutton);
		buttons.add(sortbutton);
		buttons.add(checkoutbutton);
		add(buttons);
		
		JButton nextCustomerButton = new JButton("NEXT CUSTOMER");
		add(nextCustomerButton);
		
		
		addbutton.addActionListener(e -> addItem());
		undobutton.addActionListener(e -> {
			cart.pop();
			updateCartDisplay();
		});
		sortbutton.addActionListener(e -> {
			cart.insertionSort();
			updateCartDisplay();
		});
		
		checkoutbutton.addActionListener(e -> {
			if(cart != null) {
				JOptionPane.showMessageDialog(this, "Total: $" + cart.calculateTotal(), "Checkout Complete", JOptionPane.INFORMATION_MESSAGE);
				cart.clearCart();
				updateCartDisplay();
			}
		});
		
		nextCustomerButton.addActionListener(e -> {
			try {
				currentCustomer = queue.dequeue();
				cart = currentCustomer.getCart();
				updateCartDisplay();
				updateQueueDisplay();
				
			} catch (QueueEmptyException ex) {
				JOptionPane.showMessageDialog(this, "No customers in queue.");
			}
		});
		
		
		addCustomerButton.addActionListener(e -> {
			String name = JOptionPane.showInputDialog(this, "Enter customer name:");
			if (name == null || name.trim().isEmpty()) return ;
			
			Customer newCustomer = new Customer(name.trim());
			queue.enqueue(newCustomer);
			updateQueueDisplay();
		});
		
		
		updateQueueDisplay();
		setVisible(true);
		
	}
	
	/**
	 * 
	 */
	private void updateCartDisplay() {
		StringBuilder sb = new StringBuilder();
		sb.append("Cart Items:\n");
		if (cart.isEmpty()) {
			sb.append("(empty)");
		} else {
			for (int i = 0; i < cart.getItemCount(); i++) {
				Item item = cart.getItemAt(i);
				if(item != null) {
					sb.append(item.getName()).append(" - $").append(item.getPrice()).append("\n");
				}
			}
		}
		cartDisplay.setText(sb.toString());
		
		
	}

	/**
	 * 
	 */
	private void addItem() {
		String name = JOptionPane.showInputDialog(this, "Item name:");
		if (name == null || name.isEmpty()) return;
		
		double price;
		
		try {
			price = Double.parseDouble(JOptionPane.showInputDialog(this, "Price:"));
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Invalid price.");
			return;
		}
		
		String barcode = JOptionPane.showInputDialog(this, "Barcode:");
		if (barcode == null || barcode.isEmpty()) return;
		
		cart.push(new Item(name, price, barcode, 1));
		updateCartDisplay();
	}
	
	
	/**
	 * 
	 */
	private void updateQueueDisplay() {
		String queueText;
		try {
			queueText = queue.printQueue();
		} catch (QueueEmptyException e){
			queueText = "(Queue is empty)";
		}
		queueDisplay.setText("Checkout Queue: \n" + queueText);
	}
	
}
