class Solution {
    public int minimumOperations(int[] nums) {
        int count = 0;
        for(int i = 0; i < nums.length; i++){
            if(manipulate(nums[i])){
                count++;
            }
        }
        return count;
    }
    public boolean manipulate(int num){
        if((num + 1) % 3 == 0){
            return true;
        }
        if((num - 1) % 3 == 0){
            return true;
        }

        return false;
    }
}