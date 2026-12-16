class Solution {
    public int arrayPairSum(int[] nums) {
        // approach 1
        // 1 4 3 2
        // 1 2 -> 1
        // 3 4 -> 3
        // 4
        // 1 2 3 4
        //
        Arrays.sort(nums);

        int maxSum = 0;

        for (int i = 0; i< nums.length; i+=2){
            maxSum += nums[i];
        }

        return maxSum;
    }
}