class Solution {
    public int[] concatWithReverse(int[] nums) {
        int len = nums.length * 2;
        int[] ans = new int[len];

        for(int i =0; i< len/2; i++){
            ans[i] = nums[i];
            ans[len-1-i] = nums[i];
        }
        return ans;
    }
}