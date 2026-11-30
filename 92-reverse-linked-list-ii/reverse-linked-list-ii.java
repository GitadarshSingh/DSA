class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(head==null || left == right) return head;

        ListNode t= head;
        int pos=1;
        ListNode before = null;

        while(t!=null)
        {
        if(pos<left)
        {
            before=t;
            t=t.next;
            pos++;
            continue;
        }
        int time = right-left+1;
        ListNode curr = t;
        ListNode prev = null;

         while(time-- > 0)
        {
            ListNode nex = curr.next;
            curr.next=prev;
            prev=curr;
            curr=nex;
        }
        t.next=curr;
        if(before!=null)
        {
            before.next=prev;
            return head;
        }
        else{
            return prev;
        }
        }
        return head;
        
        
    }
}