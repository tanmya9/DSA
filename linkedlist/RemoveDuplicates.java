package linkedlist;

public class RemoveDuplicates{
    public static class Node{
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

    public Node deleteDuplicates(Node head){
        Node curr=head;
        while(curr!=null && curr.next!=null){
            if(curr.data == curr.next.data){
                curr.next=curr.next.next;
            }
            else{
                curr=curr.next;
            }
        }
        return head;
    }
    
}
