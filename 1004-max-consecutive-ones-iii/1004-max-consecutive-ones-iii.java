class Solution {
    public int longestOnes(int[] nums, int k) {
         int i=0;
         int flips=0;
         int max=0;
         for(int j=0;j<nums.length;j++){
            int curr = nums[j];
            if(curr==0){
                flips++;
            }
            if(flips>k){
                while(flips>k){
                    if(nums[i]==0){
                        flips--;
                    }
                    i++;
                }
            }
             max = Math.max(max,j-i+1);
         }
         return max;
    }
}