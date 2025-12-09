import java.util.*;

public class CheckoutQueue {
	private LinkedList<Customer> qList;
	
	public CheckoutQueue() {
			this.qList = new LinkedList<Customer>();
			
		}

	/**
	 * @return
	 */
	public boolean isEmpty() {
		return (qList.isEmpty());
		}

	
	/**
	 * @return
	 */
	public int size() {
		return qList.size();
		}

	/**
	 * @return
	 * @throws QueueEmptyException
	 */
	public Customer peek() throws QueueEmptyException {
		if (! this.isEmpty()) {
			Customer peeked = qList.peek();
			return peeked;
		}
		throw new QueueEmptyException();
		}


	/**
	 * @return
	 * @throws QueueEmptyException
	 */
	public Customer dequeue() throws QueueEmptyException {
		if (! this.isEmpty()) {
			Customer c = qList.remove();
			return c;
		}
		throw new QueueEmptyException();
		}

	/**
	 * @param customer
	 */
	public void enqueue(Customer customer) {
		qList.add(customer);
		}
	

	/**
	 * @return
	 * @throws QueueEmptyException
	 */
	public String printQueue() throws QueueEmptyException {
		String queueString = "";
		if (! this.isEmpty()) {
			for (Customer item : qList) {
				queueString += item.toString() + "\n";
			}
			return queueString;
		}
		throw new QueueEmptyException(); 
		}
}
