package main;

import java.util.HashMap;
import java.util.Map;

public class LRUTest {
    public static void main(String[] args){
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(3,1);
        map.put(10,4);
        map.put(90,34);
        map.put(100,2);
        DoubleLinkedList head=null;
        DoubleLinkedList prev=null;
       for(Map.Entry<Integer,Integer> m:map.entrySet()){
           DoubleLinkedList db=new DoubleLinkedList(m.getKey(),m.getValue());
           if(head==null){
               head=db;


           }
           else{
               prev.next=db;
               db.prev=prev;

           }
           prev=db;


       }

       DoubleLinkedList dbLink=head;
       while(dbLink.next!=null){
           System.out.println(dbLink.key+"  "+dbLink.value);
           dbLink=dbLink.next;
       }


    }
}
