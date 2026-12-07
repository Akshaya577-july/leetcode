class Solution {
    public int pivotIndex(int[] nums) {
      int p=0;
      int s=0;
      int t=0;
      for(int i=0;i<nums.length;i++){
        t+=nums[i];
      }
      for(int i=0;i<nums.length;i++){
        s=t-p-nums[i];
        if(s==p){
            return i;
        }
        
        p+=nums[i];
      }
   return -1;
    }
}