class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null || k==0){
            return head;
        }

        ListNode temp=head;
        int l=1;
        while(temp.next!=null){ //CALCULATING LENGTH OF THE LIST
            temp=temp.next;
            l++;
        }

        temp.next=head; //CONNECTING THE TAIL TO HEAD, MAKING IT A CIRCULAR LINKEDLIST

        k=k % l; //AVOIDS UNNECESSARY ROTATIONS
        int steps = l-k; //WILL HELP IN IDENTIFYING NEW TAIL NODE

        ListNode newTail = head;
        for(int i=1;i<steps;i++){
            newTail = newTail.next;
        }

        //BREAKING THE CIRCULAR LIST
        ListNode newHead=newTail.next; 
        newTail.next=null;

        return newHead;
    }
}
