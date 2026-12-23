class Solution {
    public ListNode deleteDuplicates(ListNode head) {
        ListNode d = new ListNode(0, head), p = d;
        while (head != null) {
            if (head.next != null && head.val == head.next.val) {
                while (head.next != null && head.val == head.next.val)
                    head = head.next;
                p.next = head.next;
            } else {
                p = head;
            }
            head = head.next;
        }
        return d.next;
    }
}