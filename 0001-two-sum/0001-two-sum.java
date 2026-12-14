class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int n=nums[i];
            int compliment=target-n;
            if(map.containsKey(compliment)){
                return new int[]{map.get(compliment),i};
            }
            else{
                map.put(n,i);
            }
        }
        return new int[]{-1,-1};
    }
}