class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long minimum = Long.MAX_VALUE;
        int answer =0;
        long[] prefix = new long[n];
        prefix[0] = nums[0];
        for( int i=1; i< prefix.length; i++){
            prefix[i] = nums[i]+ prefix[i-1];
        }
        long total = prefix[n-1];
        for( int i=0; i< nums.length; i++){
            long cursum = prefix[i];
            int now = i+1;
            long leftavg = cursum/now;
            long remaining = n- now;
            long rightavg = (remaining ==0)? 0 : (total-cursum)/ remaining;
            long diff = Math.abs( leftavg- rightavg);
            if( diff< minimum){
                minimum = diff;
                answer = i;
            }
        }
        return answer;
    }
}