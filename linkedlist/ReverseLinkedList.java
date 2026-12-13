package linkedlist;

public class ReverseLinkedList {

	public class Node{
		int data;
		Node next;
		public Node(int data)
		{
			this.data=data;
			this.next=null;
		}
	}
	
	public static Node head;
	public static Node tail;
	
	public Node reverseLinkedList(Node head) {
		//3 pointers 
		Node prev = null;
		Node curr = head;
		Node next = null;
		
		while(curr!=null) {
			next=curr.next; //1st process to make point the next Node to the next of the current
			
			curr.next=prev; //reverse the connection
			
			prev=curr; //updating the nodes
			curr=next; //updating the nodes
		}
		return prev; //since prev will be at the last node which will is the head of the list now
	}
}
