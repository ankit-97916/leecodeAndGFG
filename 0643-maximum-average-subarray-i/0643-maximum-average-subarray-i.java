class Solution {
    public double findMaxAverage(int[] arr, int k) {
         double average  = 0;
         //caculate first window average
         for(int i=0; i<k; i++){
            average  = average+arr[i];
         }

         double maxAverage  = average;
         for(int i=k; i<arr.length; i++){
            average  =  average-arr[i-k] + arr[i];
            maxAverage = Math.max(average ,  maxAverage);
         }

         return maxAverage/k;
    }
}