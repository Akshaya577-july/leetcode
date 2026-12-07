class Solution {
  static int[] mergesort(int[] nums,int l,int h){
    if(l<h){
        int mid=(l+h)/2;
        mergesort(nums,l,mid);
        mergesort(nums,mid+1,h);
        merge(nums,l,mid,h);
    }
    return nums;
}
    static void merge(int[] nums,int l,int mid,int h){
        int n1=mid-l+1;
        int n2=h-mid;
        int[] L=new int[n1];
        int[] R=new int[n2];
        for(int i=0;i<n1;i++){
            L[i]=nums[l+i];
        }
        for(int j=0;j<n2;j++){
            R[j]=nums[mid+j+1];
        }
        int i=0,j=0,k=l;
        while(i<n1 && j<n2){
            if(L[i]<=R[j]){
                nums[k++]=L[i++];
            }else{
             nums[k++]=R[j++];
            }
        }
        while(i<n1){
            nums[k++]=L[i++];
        }
        while(j<n2){
            nums[k++]=R[j++];
        }
    }
  
    public int[] sortArray(int[] nums) {
        int n=nums.length;
       return mergesort(nums,0,n-1);

    }
    
}