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
    public ListNode reverseKGroup(ListNode head, int k) {
      ListNode temp = head;
      ListNode nextNode = null;
      ListNode prevNode = null;
      while(temp!=null){
      ListNode kth = findKthNode(temp,k);
      if(kth == null){
        if(prevNode != null){
        prevNode.next = temp;
        }
        break;
      }
      nextNode = kth.next;
      kth.next = null;
      reverse(temp);
      if(temp == head){
        head = kth;
      }else{
        prevNode.next = kth;
      }
      prevNode = temp;
      temp = nextNode;
      }  
      return head;
    }
    private ListNode findKthNode(ListNode temp,int k){
        int count = 1;
        while(temp!=null && count<k){
            temp = temp.next;
            count++;
            
        }
        return temp;   
    }
    private void reverse(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;

        }
        
    }
}
