package main;

import java.util.*;

public class ArrayPractice {
    private static void reverseR(int[] rot,int start,int end){
        int temp=0;
        while(start<end){
            temp=rot[start];
            rot[start]=rot[end];
            rot[end]=temp;
            start++;
            end--;

        }

    }
    public static void main(String[] args) {
        //duplicate element
//        int[] a={7,1,5,1,6,7};
//        HashSet<Integer> dupSet=new HashSet<>();
//      List<Integer> dup=Arrays.stream(a).filter(i->!dupSet.add(i)).boxed().toList();
//        System.out.println(dup);
//        if(!dup.isEmpty()){
//            System.out.println("true");
//        }
//        else {
//            System.out.println("false");
//        }

//  int[] a={11,7,15,2};
//  int target=9;
//  int temp=0;
//        ArrayList<Integer> indices=new ArrayList<>();
//        HashMap<Integer,Integer> mapq=new HashMap<>();
//
//        for(int i=0;i<a.length;i++){
//
//               mapq.put(a[i],i);
//
//        }
//
//        for(int i=0;i<=a.length-1;i++){
//            temp=target-a[i];
//
//            if(mapq.containsKey(temp)){
//
//                 }
//            }
//
//
//        }
//        System.out.println("indices: "+indices);
//    }
//        int[] a = {11, 7, 15, 2};
//        int target = 9;
//
//        HashMap<Integer, Integer> map = new HashMap<>();
//
//        for (int i = 0; i < a.length; i++) {
//
//            int complement = target - a[i];
//
//            if (map.containsKey(complement)) {
//                System.out.println("indices: " + map.get(complement) + ", " + i);
//                return;
//            }
//
//            map.put(a[i], i);
//   }

        // sliding window general max sum
//   int[] ar={2,3,4,1,5};
//    int k=2;
//    int sum=0;
//    int maxsum=0;
//    for(int i=0;i<k;i++){
//        sum+=ar[i];
//
//    }
//    maxsum=sum;
//    for(int i=k;i<ar.length;i++){
//        sum+=ar[i];
//        sum-=ar[i-k];
//        maxsum=Math.max(maxsum,sum);
//    }
//        System.out.println("max sum:"+maxsum);


    // max avaerage
//        int[] avr={1,12,-5,-6,50,3};
//        int k=4;
//        double sum=0;
//        double average=0;double maxaverage=0;
//
//        for(int i=0;i<k;i++){
//            sum+=avr[i];
//
//
//        }
//        average=sum/k;
//        maxaverage=average;
//        System.out.println("first average :"+sum+" "+average);
//
//        for(int i=k;i<avr.length;i++){
//            sum+=avr[i];
//            sum-=avr[i-k];
//            average=sum/k;
//            maxaverage=Math.max(maxaverage,average);
//            System.out.println("max average {}:"+i+" "+maxaverage);
//        }
//
//        System.out.println("average:"+maxaverage);
//
//        String s="abcabcbb";
//
//        Set<Character> set = new HashSet<>();
//
//        int left = 0;
//        int maxLength = 0;
//
//        for(int right = 0; right < s.length(); right++){
//
//            char ch = s.charAt(right);
//            while(set.contains(ch)){
//                set.remove(s.charAt(left));
//                left++;
//            }
//            set.add(ch);
//            maxLength=Math.max(maxLength,right-left+1);
//
//
//            // complete logic here
//
//        }
//        System.out.println("maxlength:"+maxLength);
//

        int[] rot={2,3,4,9,10,11,15};

        int shift=2;

        int n=rot.length;
        shift=shift%n;
        reverseR(rot,0,n-1);
        reverseR(rot,0,shift-1);
        reverseR(rot,shift,n-1);


       Arrays.stream(rot).forEach(n1-> System.out.println(n1));




    }
}
