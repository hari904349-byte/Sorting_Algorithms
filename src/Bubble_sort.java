/*
Constraints:
Give the array in unsorted array

Algorithm:
1.iterate i from 0 to n-1
2.iterate j from 0 to n-i-1
3.arr[j]>arr[j+1] swap
4.return arr
 */

import java.util.Arrays;

public class Bubble_sort {
    public static void main(String[] args) {
        int arr[]={5, 4, 1, 3, 2};
        int n=arr.length;
        for(int i=0;i<n-1;i++){
            for(int j=0; j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
