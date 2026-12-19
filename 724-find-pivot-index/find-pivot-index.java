class Solution {
    public int pivotIndex(int[] nums) {
        return pivot(nums);
    }

    //
    public static int pivot(int[] arr){
        // optimized with prefix-
        int[] prefix = new int[arr.length];
        prefix[0] = 0;
        for(int i=1; i<arr.length; i++){
            prefix[i] = prefix[i-1] + arr[i-1];

        }
        // suffix-
        int[] suffix = new int[arr.length];
        suffix[arr.length-1] = 0;
        for(int i=arr.length-2; i>=0; i--){
            suffix[i] = suffix[i+1] + arr[i+1];
        }
        //compre
        for(int i=0; i<arr.length; i++){
           if( prefix[i] == suffix[i]){
            return i;
           }
        }


                return -1 ; //not exixt


    }
}