import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
public class GrocerySystemTest {
	
	@Test
	public void itemTestFields() {
		Item i = new Item("Milk", 3.50, "123", 1);
		assertEquals("Milk", i.getName());
		assertEquals(3.50, i.getPrice(), 0.001);
		assertEquals("123", i.getBarcode());
		assertEquals(1, i.getQuantity());
	}
	
	 @Test
	 public void testItemSetters() {
		 Item i = new Item("Milk", 3.50, "123", 1);
	     i.setName("Eggs");
	     i.setPrice(2.75);
	     i.setBarcode("999");
	     i.setQuantity(5);

	     assertEquals("Eggs", i.getName());
	     assertEquals(2.75, i.getPrice(), 0.001);
	     assertEquals("999", i.getBarcode());
	     assertEquals(5, i.getQuantity());
	}
	 
	 @Test
	 public void testCustomerBasics() {
		 Customer c = new Customer("Alice");

		 assertEquals("Alice", c.getName());
		 assertNotNull(c.getCart());
		 assertEquals("Alice", c.toString());
	}

	 @Test
	 public void testCartPushAndCount() {
		 Cart cart = new Cart(5);
		 cart.push(new Item("A", 1.00, "111", 1));
		 cart.push(new Item("B", 2.00, "222", 1));

		 assertEquals(2, cart.getItemCount());
	    }

	    
	 @Test
	 public void testCartPop() {
		 Cart cart = new Cart(5);
		 Item a = new Item("Apple", 1.00, "111", 1);
		 Item b = new Item("Banana", 2.00, "222", 1);

		 cart.push(a);
		 cart.push(b);

		 Item popped = cart.pop();

		 assertEquals(b, popped);
		 assertEquals(1, cart.getItemCount());
	    }
	 
	 @Test
	 public void testCartInsertionSort() {
		 Cart cart = new Cart(5);
		 cart.push(new Item("C", 5.00, "003", 1));
		 cart.push(new Item("A", 1.00, "001", 1));
		 cart.push(new Item("B", 3.00, "002", 1));

		 cart.insertionSort();

		 assertEquals("A", cart.getItemAt(0).getName());
		 assertEquals("B", cart.getItemAt(1).getName());
		 assertEquals("C", cart.getItemAt(2).getName());
	    }
	 
	 @Test
	 public void testCartTotal() {
		 Cart cart = new Cart(5);
		 cart.push(new Item("A", 2.50, "111", 1));
		 cart.push(new Item("B", 3.50, "222", 1));

		 assertEquals(6.00, cart.calculateTotal(), 0.001);
	    }
	 
	 @Test
	    public void testQueueEnqueueAndSize() {
	        CheckoutQueue queue = new CheckoutQueue();
	        queue.enqueue(new Customer("Alice"));
	        queue.enqueue(new Customer("Bob"));

	        assertEquals(2, queue.size());
	    }
	 
	 
	 @Test
	 public void testQueueDequeue() throws QueueEmptyException {
		 CheckoutQueue queue = new CheckoutQueue();

		 Customer c1 = new Customer("Alice");
		 Customer c2 = new Customer("Bob");

		 queue.enqueue(c1);
		 queue.enqueue(c2);

		 assertEquals(c1, queue.dequeue());
		 assertEquals(1, queue.size());
	    }
	 
	 
	 @Test
	 public void testQueueDequeueEmptyThrows() {
		 CheckoutQueue queue = new CheckoutQueue();
		 
		 assertThrows(QueueEmptyException.class, () -> {
			 queue.dequeue();
		 });
	    }

	 @Test
	 public void testQueuePeek() throws QueueEmptyException {
		 CheckoutQueue queue = new CheckoutQueue();
	     Customer c = new Customer("Alice");
	     queue.enqueue(c);

	     assertEquals(c, queue.peek());
	     assertEquals(1, queue.size());
	    }
	 
	 
	 


}
