class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer, Integer> map = new HashMap<>();    
        
        int n = nums.length;

        int l = 0, r = n - 1;

        while(l<r){
            int sum = nums[l] + nums[r];

            if(sum > target){
                r--;
            }else if(sum < target){
                l++;
            }else{
                return new int[]{l+1,r+1};
            }
        } 

        return new int[]{};

    }

}
