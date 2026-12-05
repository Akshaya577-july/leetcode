class Solution {
    public int majorityElement(int[] nums) {
        int result=0;
        int n=nums.length;
        int count=0;
        for(int i=0;i<n;i++){
           if(count==0)
           result=nums[i];
           if(nums[i]==result)
           count++;
           else
            count--;
           
        }
       
        
    return result;
    }
}