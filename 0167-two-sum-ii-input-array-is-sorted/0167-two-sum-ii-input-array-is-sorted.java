class Solution {
    public int[] twoSum(int[] num, int target) {
        int left=0;
        int right=1;
        while(left<num.length && right<num.length){
            int curr = Math.abs(Math.abs(num[left])-Math.abs(num[right]));
            if(curr<target){
                right++;
            }else if(curr>target){
                left--;
            }else if(curr==target){
                return new int[]{left+1,right+1};
            }
        }
        return null;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna