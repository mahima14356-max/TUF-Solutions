class Solution {
    public int secondLargestElement(int[] nums) {
    int max = nums[0];
        int s_max = Integer.MIN_VALUE ;
        for(int i = 0 ; i<nums.length; i++){
            if(max < nums[i]){
                s_max = max;
                max = nums[i];
            } else if ( nums[i] < max && nums[i] > s_max){
                s_max = nums[i];
                
            }
            }
return s_max == Integer.MIN_VALUE ? -1 : s_max;
    }
}