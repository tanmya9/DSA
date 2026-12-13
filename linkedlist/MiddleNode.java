//TIME COMPLEXITY: O(N), SPACE COMPLEXITY: O(1)
package linkedlist;

public class MiddleNode {
	
	public class Node{
		int data;
		Node next;
		public Node(int data) {
			this.data=data;
			this.next=null;
		}
	}
	public static Node head;
	public static Node tail;
	
	public Node findMiddle(int data) {
		Node slow=head;
		Node fast=head;
		
		while(fast!=null && fast.next!=null) //FOR EVEN AND ODD LIST BOTH
		{
			slow=slow.next;
			fast=fast.next.next;
		}
		return slow;
	}
}
