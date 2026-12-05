class Solution {
    public int maxSubArray(int[] nums) {
        int n=nums.length;
        int oversum=nums[0];
        int currsum=nums[0];
        for(int i=1;i<n;i++){
            currsum=Math.max(nums[i],nums[i]+currsum);
            oversum=Math.max(oversum,currsum);
        }
        return oversum;
    }
}