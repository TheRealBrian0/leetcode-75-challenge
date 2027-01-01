class Solution {
    public int[] twoSum(int[] num, int target) {
        int left = 0;
        int right = num.length-1;
        while(left<right){
            if(num[left]+num[right] == target){
                return new int[]{left+1, right+1};
            }
            if(num[left]+num[right]>target){
                right--;
            }else if(num[left]+num[right]<target){
                left++;
            }
        }
        return null;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna