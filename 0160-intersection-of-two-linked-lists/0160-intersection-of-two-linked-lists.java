/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode M = headA;
        ListNode R = headB;
        while(M!=R){
            M = (M==null)?headB:M.next;
            R = (R==null)?headA:R.next;
        }
        return M;
    }
}