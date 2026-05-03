package org.lkvkn.leetcode.addtwonumbers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class SolutionTest {
    
    public ListNode createNodeFromArray(int[] numbers) {
        ListNode head = new ListNode();
        ListNode current = head;
        if (numbers.length == 0) return null;
        for (int number: numbers) {
            current.next = new ListNode(number);
            current = current.next;
        }
        return head.next;
    }

    @Test
    public void firstExample1() {
        testExample(new int[] {2, 4, 3}, new int[] {5, 6, 4}, new int[] {7, 0, 8});
    }

    @Test
    public void testExample2() {
        testExample(new int[] {0}, new int[] {0}, new int[] {0});
    }

    @Test
    public void testExample3() {
        testExample(
                new int[] {9, 9, 9, 9, 9, 9, 9}, 
                new int[] {9, 9, 9, 9},
                new int[] {8, 9, 9, 9, 0, 0, 0, 1});
    }

    private void testExample(int[] a, int[] b, int[] expected) {
        // Arrange
        ListNode l1 = createNodeFromArray(a);
        ListNode l2 = createNodeFromArray(b);
        ListNode expectedList = createNodeFromArray(expected);

        // Act
        ListNode actual = (new Solution()).addTwoNumbers(l1, l2);

        // Assert
        assertEquals(expectedList, actual);
    }
}
