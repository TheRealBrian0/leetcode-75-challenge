class Solution {
    public int maxArea(int[] height) {
        if(height.length<1){
            return 0;
        }else if(height.length==2){
            return (Math.min(height[1],height[0]));
        }
        int l = 0;
        int r = height.length-1;
        //System.out.println(l+" "+r);
        int maxVal = 0;
        while(l<r){
            //check volume        
            System.out.println(l+" "+r);
            int minSide = Math.min(height[l],height[r]);
            int vol = minSide * (r-l+1);
            maxVal = Math.max(vol,maxVal);
            if(height[l]>height[r]){
                r--;
            }else{
                l++;
            }
        }
        return maxVal;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna