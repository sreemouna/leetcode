class Solution {
    public int maxArea(int[] height) {
        int left=0;
        int right=height.length-1;
        int ans=Integer.MIN_VALUE;
        while(left<right){
            int length=Math.min(height[left],height[right]);
            ans=Math.max(ans,(right-left)*length);
            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }
        return ans;
    }
}