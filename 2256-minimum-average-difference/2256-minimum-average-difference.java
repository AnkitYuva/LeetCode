class Solution {
    public int minimumAverageDifference(int[] nums) {
        long min = Long.MAX_VALUE;
        int n = nums.length;
        long sum1 = 0;
        long sum = 0;
        int ans = 0;
        for(int i = 0; i < n; i++){
            sum += nums[i];
        }
        for(int i = 0; i < n; i++){
            sum1 += nums[i];
            long avg = Math.abs((sum1 / (i+1)) - (i == n-1 ? 0 :(sum - sum1) / (n - i - 1)));
            if(avg < min){
                min = avg;
                ans = i;
            }
        }
        return ans;
    }
}