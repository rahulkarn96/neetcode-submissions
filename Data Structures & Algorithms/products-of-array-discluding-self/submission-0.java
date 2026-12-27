class Solution {
    public int[] productExceptSelf(int[] nums) {

        int[] output = new int[nums.length];
        int zeros = 0;
        int firstzeroposition = 0;
        int product = 1;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                zeros++;
                firstzeroposition = i;
                if(zeros >= 2) {
                    return output;
                }
                continue;
            } 
            product *= nums[i];

        }

        if (zeros == 1) {
            output[firstzeroposition] = product;
            return output;
        }

        for (int i = 0; i < nums.length; i++) {
            output[i] = product/nums[i];
        }

        return output;

    }
}  
