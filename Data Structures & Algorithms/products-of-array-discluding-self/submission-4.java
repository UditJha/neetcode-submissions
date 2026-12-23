class Solution {
    public int[] productExceptSelf(int[] nums) {

        boolean isZeroPersent = false;
         int numOfZero = 0;
        int mult = 1;

        for (int i=0; i<nums.length; i++)
        {
            if(nums[i] == 0)
            {
                isZeroPersent = true;
               numOfZero++;
               
            } else {
                mult = mult*nums[i];
            }
        }

        for (int j=0; j<nums.length; j++)
        {
            if(isZeroPersent && nums[j] != 0) {
                nums[j] = 0;
             }  else if(isZeroPersent && nums[j] == 0 && numOfZero == nums.length || numOfZero>1 ) {
                nums[j] = 0;
            } else if(isZeroPersent && nums[j] == 0) {
                nums[j] = mult;
            }
            else 
            {
                nums[j] = mult/nums[j];
            }
        }

        return nums;
        
    }
}  
