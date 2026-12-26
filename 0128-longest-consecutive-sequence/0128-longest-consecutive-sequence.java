class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length<=1) return nums.length;
        HashSet<Integer> set= new HashSet<>();
        for(int n: nums) set.add(n);
        int maxLen=0;
        for(int n: set){
            if(!set.contains(n-1)){
                int x=n;
                int cnt=1;
                while(set.contains(x+1)){
                    x++;
                    cnt++;
                }
                maxLen=Math.max(maxLen,cnt);
            }
        }
        return maxLen;
    }
}