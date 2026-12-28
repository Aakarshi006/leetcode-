class Solution {
    public void moveZeroes(int[] nums) {
        int n=nums.length;
        int j=0,temp;
        for(int i=0;i<n;i++)
        {
            if(nums[i]!=0){
                if(i!=j){
                    temp=nums[i];
                    nums[i]=nums[j];
                    nums[j]=temp;
                }
                j++;
            }
        }
    }
}