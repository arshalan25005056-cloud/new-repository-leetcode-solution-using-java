class Solution {
    public boolean check(int[] arr) {
        int n = arr.length;
        int  dip = 0;
        for(int i=0;i<n;i++){
            if(arr[i]>arr[(i+1)%n]) dip++;
        }
        return dip<=1;
    }
}