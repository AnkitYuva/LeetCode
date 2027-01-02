class Solution {
    public int secondHighest(String s) {
        int large = -1;
        int slarge = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(num > large){
                    slarge = large;
                    large = num;
                }else if(num > slarge && num != large){
                    slarge = num;
                }
            }
        }
        return slarge;
    }
}