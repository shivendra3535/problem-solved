class Solution {
    public int maxSubArray(int[] nums) {
        int maxSum=Integer.MIN_VALUE;
        int curr=0;
        for(int n: nums){
            curr=Math.max(curr+n,n);
            maxSum=Math.max(maxSum,curr);
        }
        return maxSum;
    }
}