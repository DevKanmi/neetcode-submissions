class Solution {
    public int[] sortArrayByParity(int[] nums) {

        int[] res = new int[nums.length];
        int idx = 0;
        int i = 0;

        while(i < nums.length){
            if(nums[i] % 2 == 0){
                res[idx] = nums[i];
                idx++;
            }
            i++;
        }

        i = 0;
        while(i < nums.length){
            if(nums[i] % 2 == 1){
                res[idx] = nums[i];
                idx++;
            }
            i++;
        }
        
        return res;
    }
}