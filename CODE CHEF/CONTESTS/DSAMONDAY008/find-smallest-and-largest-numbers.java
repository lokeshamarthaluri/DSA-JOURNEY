class Solution {
public int[] findMinMax(int n, int[] arr) {
    //write your code  here 
    int max = arr[0];
    int min = arr[0];
    for(int i=1;i<n;i++){
        if(arr[i]<min){
            min = arr[i];
        }
        if(arr[i]>max){
            max = arr[i];
        }
    }
    return new int[]{min ,max};
}
}