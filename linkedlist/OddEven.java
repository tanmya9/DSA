class Solution {
    public ListNode oddEvenList(ListNode head) {

        if(head == null || head.next==null){
            return head;
        }
        
        ListNode odd=head;
        ListNode even=head.next;
        ListNode evenHead=even;

        while(even!=null && even.next!=null){
            odd.next=even.next; //ODD POINTS TO THE NODE NEXT TO EVEN
            odd=odd.next; //ODD MOVES TO THE NODE NEXT TO EVEN

            even.next=odd.next;
            even=even.next;
        }
        odd.next=evenHead; //THIS CONNECTS THE LAST NODE TO THE BEGINNING OF THE LIST
        return head;
        
    }
}
