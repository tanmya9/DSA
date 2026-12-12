package linkedlist;

public class MergeTwoList {
    public class Node{
        int data;
        Node next;
        public Node(int data)
        {
            this.data=data;
            this.next=null;
        }
        public static Node head;
        public static Node tail;

        public Node mergeTwoList(Node list1, Node list2){
            if(list2==null) return list1;
            if(list1==null) return list2;

            if(list1.data < list2.data)
            {
                list1.next=mergeTwoList(list1.next, list2);
                return list1;
            }
            else{
                list2.next=mergeTwoList(list1, list2.next);
                return list2;
            }
        }
    }
}
