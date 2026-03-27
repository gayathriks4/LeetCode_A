package main;

import java.util.Arrays;

public class RotateSum {
    public static void rotate(int[] rot,int start,int end) {
        int temp = 0;
        while (start < end) {
            temp = rot[start];
            rot[start] = rot[end];
            rot[end] = temp;
            start++;
            end--;
        }
    }
        public static int search(int[] nums,int target){

            int left = 0;
            int right = nums.length - 1;

            while(left <= right){

                int mid = left + (right-left)/2;

                if(nums[mid] == target)
                    return mid;

                if(nums[left] <= nums[mid]){

                    if(target >= nums[left] && target < nums[mid])
                        right = mid - 1;
                    else
                        left = mid + 1;

                }else{

                    if(target > nums[mid] && target <= nums[right])
                        left = mid + 1;
                    else
                        right = mid - 1;
                }
            }

            return -1;
        }



    public static void main(String[] args) {


    int[] rotate = {23, 14, 8, 12, 30, 20,40,26};
    int k = 4;
    int shift=k%(rotate.length-1);
    rotate(rotate,0,shift-1);
    rotate(rotate,shift,rotate.length-1);
    rotate(rotate,0,rotate.length-1);
    Arrays.stream(rotate).forEach(n1-> System.out.println(n1));
}

}
