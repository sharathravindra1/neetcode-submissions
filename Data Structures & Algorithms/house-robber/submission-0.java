class Solution {
    public int rob(int[] nums) {
        {
        int  oneBack = 0;
        int twoBack = 0;
        int best;
        for (int num:nums){
            int option1 = num +twoBack;
            int option2 = oneBack;
            best = Math.max(option1, option2);
            twoBack = oneBack;
            oneBack = best;
        }
        return oneBack;
    }
    }
}
