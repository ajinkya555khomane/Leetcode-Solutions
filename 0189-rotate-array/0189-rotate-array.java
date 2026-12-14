class Solution {
    public void rotate(int[] nums, int k) {
        //approach 2

        k = k % nums.length;

        // 5 6 7 1 2 3 4
        // k = 3
        // 5 6 7 1 2 3 4 arr
         
        int [] arr = new int[nums.length];
        for(int i = 0; i < nums.length; i++){
            arr[(i + k) % nums.length] = nums[i];
        }

        for ( int i = 0; i < nums.length; i++){
            nums[i] = arr[i];
        }
    }
}