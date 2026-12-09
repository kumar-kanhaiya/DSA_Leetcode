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
    public ListNode sortList(ListNode head) {

    // Base condition
    if(head == null || head.next == null) {
        return head;
    }

    ListNode mid = middle(head);

    ListNode left = sortList(head);
    ListNode right = sortList(mid);

    return mergeSort(left, right);
}
    public ListNode mergeSort(ListNode l1, ListNode l2){
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        while(l1 != null && l2 != null){
            if(l1.val < l2.val){
                tail.next = l1;
                l1 = l1.next ;
                tail = tail.next;
            }
            else{
                tail.next = l2;
                l2 = l2.next;
                tail = tail.next;
            }
        }
        tail.next = (l1 != null)? l1 : l2;
        return dummy.next;
    }
        public ListNode middle(ListNode head) {
        ListNode prev = null;
        ListNode fast = head;
        ListNode slow = head;
        int length = 0;

        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next; 
        }
        if (prev != null) {
                prev.next = null; // Important: break the list into two parts
            }
        return slow;

    }
}