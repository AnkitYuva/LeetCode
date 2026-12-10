class Solution {
    public int countDominantElements(int[] nums) {
        int n = nums.length;
        int count = 0;
        if(n == 1){
            return 1;
        }
        for(int i = 0; i < n; i++){
            if(i == 0 && n > 1){
                if(nums[i] >= nums[i+1]){
                    count++;
                }
            }else if(i == n - 1 && i != 0){
                if(nums[i] >= nums[i-1]){
                    count++;
                }
            }else{
                if(i + 1 < n){
                    double avg = (nums[i-1] + nums[i+1])/2.0;
                    int res = Double.compare(avg,nums[i]);
                    if(res == -1 || res == 0){
                        count++;
                    }
                }
            }
        }
        return count;
    }
}