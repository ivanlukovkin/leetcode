package org.lkvkn.leetcode.addtwonumbers;

public class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if (l1 == null && l2 == null) return null;
        ListNode result = new ListNode(0);
        int a = l1 == null ? 0 : l1.val;
        int b = l2 == null ? 0 : l2.val;
        int c = a + b; 
        result.val = c % 10;
        if (c / 10 == 1) {
            if (l1 == null) {
                if (l2.next == null) l2.next = new ListNode(1);
                else l2.next.val++;
            }
            else {
                if (l1.next == null) l1.next = new ListNode(1);
                else l1.next.val++;
            }
        }
        result.next = addTwoNumbers(l1 == null ? null : l1.next, 
                l2 == null ? null : l2.next);
        return result;
    }
}