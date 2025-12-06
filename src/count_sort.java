

/*
BASIC CONSTRAINTS :
it is not comparision based sorting
it is done with small values
it is done with frequency concept

ALGORITHM :
1. iterate the array and find the maximum element
2. create the countarray with size (max+1)
3. iterate the given array and incremnt the value position in count array
4.create ans array with size the given array
5.iterate given in reverse order ans[countarray[arr[i]]-1]
6.return ans array
*/

import java.util.ArrayList;
import java.util.Arrays;

public class count_sort {
    public static void main(String[] args) {
        int arr[]={1, 4, 0, 2, 1, 1};
        int ans[]=new int[arr.length];
        int max=-1;
        for(int x: arr){
            max=x>max?x:max;
        }
        int count[]=new int[max+1];
        for(int x: arr){
            count[x]++;
        }

        for(int i=1;i<count.length;i++){
            count[i]=count[i]+count[i-1];
        }
        for(int j=count.length-1;j>=0;j--){
            int val=arr[j];
            int index=count[val]-1;

            ans[index]=arr[j];
            count[val]--;
        }
        System.out.println(Arrays.toString(ans));

    }

}
