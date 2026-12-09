class Solution {
    public String[] assignUmbrella(int[] rain) {
        String[] ans = new String[rain.length];
        int a = 0;
        int b = 0;
        int n = rain.length;
        for(int i = 0; i < n; i++){
            boolean alice = i + 1 < n && rain[i] == rain[i+1] && rain[i] == 1;
            boolean bob = rain[i] == 1;
            if(!alice && !bob){
                ans[i] = "None";
            }else if(alice && (!bob || a <= b)){
                ans[i] = "Alice";
                a++;
            }else{
                ans[i] = "Bob";
                b++;
            }
        }
        return ans;
    }
}