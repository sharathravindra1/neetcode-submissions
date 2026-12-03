class Solution {
    public int maxSubArray(int[] nums) {{
        int best = nums[0];
        int curr = 0;
        for(Integer num: nums){
            curr  = num+curr;
            best = Math.max(best, curr);
            if(curr<0){
                curr = 0;
            }
        }

        return best;
    }}
}
