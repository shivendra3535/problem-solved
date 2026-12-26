class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> res= new ArrayList<>();
        for(int i=0; i<=nums.length-3; i++){
            if(i>0 && nums[i]==nums[i-1]) continue;
            int j=i+1;
            int k=nums.length-1;
            while(j<k){
                int sum=nums[i]+nums[j]+nums[k];
                if(sum==0){
                    List<Integer> ds= new ArrayList<>();
                    ds.add(nums[i]);
                    ds.add(nums[j]);
                    ds.add(nums[k]);
                    res.add(ds);
                    j++;
                    k--;
                    while(j<k && nums[j]==nums[j-1]) j++;
                    while(j<k && nums[k]==nums[k+1]) k--;
                }
                else if (sum>0) k--;
                else j++;
            }
        }
        return res;
    }
}