package org.lkvkn.leetcode.addtwonumbers;

public class ListNode {
    
    int val;
    ListNode next;
    
    ListNode() {}
    
    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    @Override
    public boolean equals(Object other) {
        if (!(other instanceof ListNode otherListNode)) return false;
        boolean equalsValues = this.val == otherListNode.val;
        return equalsValues && (
            this.next == null ? null == otherListNode.next
                : this.next.equals(otherListNode.next)
        );
    } 
}