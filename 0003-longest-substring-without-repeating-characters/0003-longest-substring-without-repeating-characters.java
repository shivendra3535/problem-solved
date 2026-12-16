class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen=0;
        HashMap<Character, Integer> map= new HashMap<>();
        int left=0;
        for(int right=0; right<s.length(); right++){
            char c=s.charAt(right);
            if(map.containsKey(c)){
                left= Math.max(left,map.get(c)+1);
            }
            map.put(c,right);
            maxLen=Math.max(maxLen,right-left+1);
        }
        return maxLen;
    }
}