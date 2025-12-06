/*
Constraints:

Given array is unsorted sort them into incresing order

Algorithm :

1.iterate i from 0 to n
2.initialize key as arr[i]
3.iterate j from i-1 to 0 and arr[j]>key
4.swap arr[j+1] as arr[j]
5.when j ends swap arr[j+1] to key
6 return arr
 */

import java.util.Arrays;

public class Insertion_sort {
    public static void main(String[] args) {
        int arr[]={5, 2, 1, 4, 3};
        int n=arr.length;
        for(int i=1;i<n;i++){
            int j=i-1;
            int key=arr[i];
            while(j>=0 && arr[j]>key){
                arr[j+1]=arr[j];
                j--;
            }
            arr[j+1]=key;
        }
        System.out.println(Arrays.toString(arr));
    }
}
