class Solution {
    public int findMin(int[] nums) {
        // 회전되었다 하더라도 오름 차순은 맞음.. 
        // left right? 

        // 흠.. 모르곘는데. ㅋㅋㅋ 

        
        int left = 0 ; 
        int right = nums.length -1; 

        while(left < right){
            int mid = (left + right) / 2;
            int num = nums[mid];

            if(num <= nums[right]){
                right = mid;
            }else{
                left = mid + 1;
            }
        }
        return nums[right];

    }
}