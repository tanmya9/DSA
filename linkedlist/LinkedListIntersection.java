 //BRUTE FORCE APPROACH: FIRST CALCULATE LENGHTS OF BOTH LIST, MOVE THE LIST OF GREATER LENGTH AHEAD BY THE DIFFERENCE OF LENGTHS SO THAT THEY POINT IN THE SAME LINE. MOVE THE POINTER ONE AT A TIME ADN RETURN THE NODE AT WHICH THEY MEET.
//TIME COMPLEXITY: O(N+M)
// public class Solution {
//     public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
//     {
//         //CALCULATING THE LENGTH OF 1ST LINKEDLIST
//         int lenA=0, lenB=0;
//         ListNode temp=headA;
//         while(temp!=null){
//             temp=temp.next;
//             lenA++;
//         }

//         //CALCULATING THE LENGTH OF 2ND LINKEDLIST
//         temp = headB;
//         while(temp!=null){
//             temp=temp.next;
//             lenB++;
//         }

//         ListNode p1=headA;
//         ListNode p2=headB;

//         if(lenA>lenB){
//             int diff = lenA-lenB;
//             for(int i=0;i<diff;i++)
//             {
//                 p1=p1.next;
//             }
//         }
//         else
//         {
//             int diff=lenB-lenA;
//             for(int i=0;i<diff;i++)
//             {
//                 p2=p2.next;
//             }
//         }

//         while(p1!=p2)
//         {
//             p1=p1.next;
//             p2=p2.next;
//         }
//         return p1;
//     }
// }


//OPTIMAL APPROACH: Start one pointer at each head and move both one step at a time. When a pointer reaches the end of its list, send it to the head of the other list. Each pointer then walks m + n steps in total, so they meet at the intersection, or both reach null together if there isn't one
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) 
    {
        if(headA == null ||headB == null){
            return null;
        }
        ListNode tempA = headA;
        ListNode tempB = headB;
        while(tempA!=tempB){
            tempA=tempA.next;
            tempB=tempB.next;
            if(tempA==tempB){
                return tempA;
            }
            if(tempA==null){
                tempA=headB;
            }
            if(tempB==null){
                tempB=headA;
            }
        }
        return tempA;
    }
}
