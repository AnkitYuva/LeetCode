class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
        int[][] rev = new int[nums.length][2];
        int idx = 0;
        for(int num : nums){
            int r = 0;
            int tmp = num;
            while(num != 0){
                int d = num % 10;
                r = r * 10 + d;
                num /= 10;
            }
            rev[idx][0] = r;
            rev[idx++][1] = tmp;
        }
        for(int i = 0; i < nums.length; i++){
            if(!set.contains(rev[i][0])){
                return rev[i][1];
            }
        }
        return -1;
    }
}