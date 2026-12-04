class Solution {
    public ListNode swapPairs(ListNode head) {
        // Edge case: 0 or 1 node
        if (head == null || head.next == null) {
            return head;
        }

      // manullay sswasp them 
        ListNode first = head;
        ListNode second = head.next;

        first.next = second.next;
        second.next = first;
        head = second; // New head of the list

        //Iterate through the remaining pairs
        ListNode prev = first; // Tail of the swapped pair
        while (prev.next != null && prev.next.next != null) {
            first = prev.next;
            second = prev.next.next;

            // Swap the pair
            first.next = second.next;
            second.next = first;
            prev.next = second;

            // Move prev forward to the end of the swapped pair
            prev = first;
        }

        return head;
    }
}