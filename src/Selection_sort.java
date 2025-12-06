
/*
-----------Selection Sort------------

Constrains:
The given array is unsorted

Algorithm :
1.iterate i from 0 to n-1
2.intialize min as arr[i]
3. iterate j from i+1 to n and change the value of min based on the j pointer
4. when j comes out from iteration swap min and i
5. return arr
 */

import java.util.Arrays;

public class Selection_sort {

    public static void main(String[] args) {
        int arr[]={1, 4, 7, 3, 2};

        for(int i=0;i<arr.length-1;i++){
            int min=arr[i];
            int minIndex=i;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]<min){
                    min=arr[j];
                    minIndex=j;
                }
            }
            int temp=arr[i];
            arr[i]=arr[minIndex];
            arr[minIndex]=temp;

        }
        System.out.println(Arrays.toString(arr));
    }
}
