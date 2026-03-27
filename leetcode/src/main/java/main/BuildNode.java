package main;

public class BuildNode {


    public static void main(String[] args){
        BuildNode bd=new BuildNode();
        //bd.build();
       // bd.reverseLinkedList();
        //bd.sortList();
        //bd.findMiddle();
       // bd.removeElement();
        bd.detectCycle();

    }

    public ListNode build(int[] ar){
        ListNode first=new ListNode();
        ListNode next=first;
    for(int num: ar) {
        next.next = new ListNode(num);
        next=next.next;
    }
    ListNode temp=first.next;


//    while (temp!=null){
//        System.out.println(temp.val);
//        temp=temp.next;
//    }
    return temp;
    }

    public void reverseLinkedList(){
        int[] ar={2,3,4,9,10,12};

        ListNode node=build(ar);
        ListNode prev=null;
        ListNode current=node;
        ListNode reversedList;

        while(current!=null){
            ListNode next=current.next;

          current.next=prev;

          prev=current;
          current=next;

        }
        reversedList=prev;
        while (reversedList!=null){
            System.out.println(reversedList.val);
            reversedList=reversedList.next;
        }

    }

    public void sortList(){
        int[] ar={2,3,4,9,10,12};
        int[] ar1={1,5,7,8};
        ListNode sort1=build(ar);
        ListNode sort2=build(ar1);
        ListNode finalOp=new ListNode(0);
        ListNode pointerOp=finalOp;

        while(sort1!=null && sort2!=null){
            if(sort1.val<sort2.val){


                pointerOp.next=sort1;
                sort1=sort1.next;



            }
            else{

                pointerOp.next=sort2;
                sort2=sort2.next;


            }
            pointerOp=pointerOp.next;

        }
        // attach remaining
        if(sort1 != null){
            pointerOp.next = sort1;
        }
        if(sort2 != null){
            pointerOp.next = sort2;
        }

        //finalOp=pointerOp.next;
      ListNode res= finalOp.next;
        System.out.println("finalOP"+finalOp.next);

    }

    public void findMiddle(){
        int[] ar={2,3,4,5,6,7,8,9,0};
        ListNode li=build(ar);
        ListNode slow=li;
        ListNode fast=li;

        while((fast!=null) &&(fast.next!=null)){
            slow=slow.next;
            fast=fast.next.next;
        }
        System.out.println("middle:"+slow.val);

    }


    public void removeElement(){
        int[] ar={2,3,4,7,8,9,10};

        ListNode ele=build(ar);

        ListNode prev=null;
        ListNode current=ele;
        int n=7;

        int count=0;
//        while(ele!=null){
//            count++;
//            ele=ele.next;
//
//        }

        while(current!=null){
            count++;
            if(count==n){
                if (prev == null) {
                    ele=ele.next;
                }
                else
                    prev.next=current.next;
                break;

            }
            prev=current;
            System.out.println(prev.val);
            current=current.next;


        }

        System.out.println(ele.next);



    }

    public void detectCycle(){
        int[] ar={2,5,8,1,3,5};
       ListNode li= build(ar);
       ListNode prev=null;
       ListNode dli=li;
       ListNode slowD=dli;
       ListNode fastD=dli;
       boolean duplicate=false;
       do{
           prev=li.next;
           if(li.next.next==null){
              li.next.next=li;
              break;

           }
           li=li.next;

       }while(li.next!=null);


        System.out.println(dli);

        while(fastD!=null && fastD.next!=null){
            slowD=slowD.next;
            fastD=fastD.next.next;
            if(slowD==fastD){
                duplicate=true;
                break;
            }

        }
        System.out.println(slowD +" "+duplicate);


    }
}
