 //BRUTE FORCE APPROACH
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        //CALCULATING THE LENGTH OF 1ST LINKEDLIST
        int lenA=0, lenB=0;
        ListNode temp=headA;
        while(temp!=null){
            temp=temp.next;
            lenA++;
        }

        //CALCULATING THE LENGTH OF 2ND LINKEDLIST
        temp = headB;
        while(temp!=null){
            temp=temp.next;
            lenB++;
        }

        ListNode p1=headA;
        ListNode p2=headB;

        if(lenA>lenB){
            int diff = lenA-lenB;
            for(int i=0;i<diff;i++)
            {
                p1=p1.next;
            }
        }
        else
        {
            int diff=lenB-lenA;
            for(int i=0;i<diff;i++)
            {
                p2=p2.next;
            }
        }

        while(p1!=p2)
        {
            p1=p1.next;
            p2=p2.next;
        }
        return p1;
    }
}
