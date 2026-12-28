class Solution {
    public int largestElement(int[] nums) {
        int largest = nums[0];
        for (int i = 0; i<nums.length -1; i++){
            if(largest < nums[i+1])
                largest = nums[i+1];
        }
        return largest;
    }
}