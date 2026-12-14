class Solution {
    public int largestRectangleArea(int[] heights) {
       int maxArea = 0;
       int n = heights.length;
       Stack<Integer>stack = new Stack<>();
       for(int i = 0;i<=n;i++){
        int currHeight = (i==n)?0:heights[i];
        while(!stack.isEmpty() && heights[stack.peek()]>currHeight){
          int height = heights[stack.pop()];
          int leftMin = stack.isEmpty()?-1:stack.peek();
          int width = i - leftMin - 1;
          int area = height * width;
          maxArea = Math.max(area,maxArea);
        }
        stack.push(i);
       } 
       return maxArea;
    }
}
