/*
Constraints:
The given array is unsorted and it is in 0-n or 1-n

Algorithm:
1.iterate i from 0 to n
2.initialize j=arr[i]
3.iterate while arr[i] not equal to arr[j]
4. swap arr[i] and arr[j]
5. return arr

 */

import java.util.Arrays;

public class cycle_sort {
    public static void main(String[] args) {
        int arr[]={5, 4, 2, 1, 3};
        int i=0;
        while(i<arr.length){
            int j=arr[i]-1;
            if(arr[i]!=arr[j]){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
            else{
                i++;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
