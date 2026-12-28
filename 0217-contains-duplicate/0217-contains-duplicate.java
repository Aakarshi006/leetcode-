/*class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        for(int i=1;i<n;i++)
        {
            if(nums[i]==nums[i-1]){
                return true;
            }
        }
        return false;
    }
}*/

class Solution {
    public boolean containsDuplicate(int[] nums) {
        int n=nums.length;
        Set <Integer> HashSet= new HashSet<>();
        for(int i=0;i<n;i++){
            if(!HashSet.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}