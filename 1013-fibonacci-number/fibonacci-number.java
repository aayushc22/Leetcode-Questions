class Solution {
    public int fib(int n) {

        if(n==0) return 0;
        if(n==1||n==2) return 1;

        int arr[] = new int[n+1];
        for(int i=0;i<n+1;i++){
            arr[i]=-1;
        }

        if(arr[n]!=-1) return arr[n];
        arr[n]=fib(n-1)+fib(n-2);

        return arr[n];
        
    }
}