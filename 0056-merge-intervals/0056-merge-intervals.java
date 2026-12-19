class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a,b)->Integer.compare(a[0],b[0]));
        List<int[]> result=new ArrayList<>();
        int []newInterval= intervals[0];
        result.add(newInterval);
        for(int i[]:intervals){
            if(i[0]<=newInterval[1]){
                newInterval[1]=Math.max(i[1],newInterval[1]);
            }
            else{
                newInterval=i;
                result.add(i);
            }
        }
        int [][] ans= new int[result.size()][2];
        for(int i=0; i<result.size(); i++){
            ans[i]=result.get(i);
        }
        return ans;
    }
}