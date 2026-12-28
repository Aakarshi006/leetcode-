/*class Solution {
    public int maxSubArray(int[] nums) {
         int maxsum=Integer.MIN_VALUE;
         int n=nums.length;
         for(int i=0;i<n;i++){                //BRUTE FORCE
            int sum=0;
            for(int j=i;j<n;j++){
                sum=sum+nums[j];
                maxsum=Math.max(sum,maxsum);
            }
        }
        return maxsum;
    }
}*/

class Solution {
    public int maxSubArray(int[] nums) {
         int maxsum=Integer.MIN_VALUE;
         int sum=0;
         int n=nums.length;
         for(int i=0;i<n;i++){
            sum=sum+nums[i];            //KADANE's Algorithm
            if(sum>maxsum){
                maxsum=sum;
            }
            if(sum<0){
                sum=0;
            }
        }
        return maxsum;
    }
}