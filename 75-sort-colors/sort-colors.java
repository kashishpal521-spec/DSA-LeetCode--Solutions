class Solution {
    
        private void swap(int index1,int index2,int[] nums){
            int temp = nums[index1];
            nums[index1]=nums[index2];
            nums[index2]=temp;
        }
        public void sortColors(int[] nums) {
        int index=0;
        int left=0;
        int right=nums.length-1;
        while(index<=right){
            if(nums[index]==0){
                swap(index,left,nums);
                left++;
                index++;

            }
            else if(nums[index]==1){
                index++;

            }
            else{
                swap(index,right,nums);
                right -=1;

            }

        }
        
    }
}