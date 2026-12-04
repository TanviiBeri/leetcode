class Solution {
    public int maxArea(int[] height) {
        int h= height.length;
        int area=0;
        int width;
        int left=0;
        int right=h-1;
        int maxA = 0;

        while(left<right){
                width= right-left;
                area= width * Math.min(height[right], height[left]);
                maxA= Math.max(maxA, area);
                if(height[right]< height[left]){
                    right--;
                }
                else
                    left++;
                
            }
            return maxA;
        }
    }
