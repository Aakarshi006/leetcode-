/*class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int longest=0;
        for(int i=0;i<n;i++){
            int current=nums[i];
            int length=1;

            while(true){                    //Brute Force
                boolean found=false;
                for(int j=0;j<n;j++){
                    if(nums[j]==current+1){
                        found=true;
                        break;
                    }
                }
                if(found){
                    current++;
                    length++;
                }
                else{
                    break;
                }
            }
            longest = Math.max(longest,length);
        }
        return longest;
    }
}*/


/*class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        Arrays.sort(nums);
        int length=1;
        int longest=1;                  //Sorting(better)
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                continue;
            }
            if(nums[i]==nums[i-1]+1){
                length++;
            }
            else{
                 length=1;
            }
            longest=Math.max(length,longest);
        }
        return longest;
    }
}*/


class Solution {
    public int longestConsecutive(int[] nums) {
        int n=nums.length;
        int longest=0;
        Set<Integer>Set=new HashSet<>();
        for(int i=0;i<n;i++){
            Set.add(nums[i]);
        }
        for(int current : Set){
            if(!Set.contains(current-1)){
                int correctno=current;
                int length=1;
                while(Set.contains(correctno+1)){
                    correctno=correctno+1;
                    length++;
                }
                longest=Math.max(longest,length);
            }
        }
        return longest;
    }
}