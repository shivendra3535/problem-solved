class Solution {
    public String digitSum(String s, int k) {
        while(s.length()>k){
            int win=1;
            StringBuilder sb= new StringBuilder();
            int n=0;
            for(int i=0; i<s.length(); i++){
                if(win==k+1){
                    sb.append(n);
                    win=1;
                    n=0;
                }
                n += s.charAt(i) - '0';
                win++;
            }
            sb.append(n);
            s=sb.toString();
        }
        return s;
    }
}