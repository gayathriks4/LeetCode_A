package main;

import java.util.HashMap;
import java.util.HashSet;

public class LongestSubArray {
    public static boolean isPalindrome(String s){
        int left=0;
        int right=s.length()-1;

        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                System.out.println("not palindrome");
                return false;
            }
            left++;
            right--;


        }
        return true;

    }
    public static void main(String[] args) {

        //longest subarray without repeating
//        String s="abbafghjk";
//        int left=0;
//        int right=0;
//        int max=0;
//        HashSet<Character> ch=new HashSet<>();
//        for(int i=0;i<s.length();i++){
//
//            while(ch.contains(s.charAt(i))){
//                ch.remove(s.charAt(left));
//                left++;
//            }
//            ch.add(s.charAt(i));
//            max=Math.max(max,i-left+1);
//
//
//
//        }
//        System.out.println("maximum length:"+max);

//        String s="eceba";
//        int left=0;
//        int count=0;
//        int max=0;
//        HashMap<Character,Integer> distinct=new HashMap<>();
//        for(int right=0;right<s.length();right++){
//            distinct.put(s.charAt(right),distinct.getOrDefault(s.charAt(right),0)+1);
//            while (distinct.size() > 2) {
//
//                distinct.put(s.charAt(left),distinct.getOrDefault(s.charAt(left),0)-1);
//                if(distinct.get(s.charAt(left))==0){
//                    distinct.remove(s.charAt(left));
//
//                }
//                left++;
//            }
//            max=Math.max(max,right-left+1);
//
//
//
//        }
//        System.out.println(max);

        String s="A man, a plan, a canal: Panama";
        s=s.replaceAll("[^A-Za-z0-9]","").toLowerCase();
        System.out.println(s);
        System.out.println(isPalindrome(s));




    }
}
