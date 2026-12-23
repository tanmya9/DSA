/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

      ListNode dummy = new ListNode(-1);
      ListNode curr=dummy;
      int sum=0, carry=0;

      while(l1!=null || l2!=null || carry!=0){

        sum=carry;
        if(l1!=null){
          sum=sum+l1.val;
          l1=l1.next;
        }
        if(l2!=null){
          sum=sum+l2.val;
          l2=l2.next;
        }

        int digit = sum % 10; //TAKES OUT THE LAST DIGIT TO BE ADDED IN THE RESULT NODE
        carry = sum / 10; //TAKES OUT THE FIRST DIGIT AS A CARRY AND ADDS IT IN THE SUM IN THE FIRST LINE
        curr.next=new ListNode(digit); //CREATES A NEW NODE AND ASSIGNS DIGIT AS THE VALUE
        curr=curr.next; //MOVES CURR TO THE NEW NODE
      }
      return dummy.next;
    }
