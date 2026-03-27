package main;

import main.ListNode;


class NodeClass
{
    ListNode op=new ListNode(0);
    ListNode op1=op;
    int digit=0;
    int carry=0;

    public static ListNode buildList(int[] ar){
        ListNode dummy = new ListNode(0);
        ListNode current = dummy;

        for(int num : ar){
            current.next = new ListNode(num);
            current = current.next;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        NodeClass ns=new NodeClass();
        int[] a = {2,4,3};
        int[] b = {5,6,4};
         ListNode l1=buildList(a);
         ListNode l2=buildList(b);
        ListNode op=ns.addTwoNumbers(l1,l2);
        System.out.println(op.val);

    }


    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        while(l1!=null && l2!=null){
            digit= l1.val+l2.val+carry;
            carry=digit/10;
            digit=digit%10;
            //op.val=digit;
            op1.next=new ListNode(digit);
            op1=op1.next;
            if(l1!=null)l1=l1.next;
            if(l2!=null)l2=l2.next;


        }
        return op.next;

    }
}