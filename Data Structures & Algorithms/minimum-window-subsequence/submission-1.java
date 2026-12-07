class Solution {
    public String minWindow(String s1,String s2){
        char[] str = s1.toCharArray();
        char[] pat = s2.toCharArray();
        int n = str.length;
        int m = pat.length;
        int i = 0, j = 0;
        int bestLen = Integer.MAX_VALUE;
        int start = -1, end = -1;
        int t = 0;
        while(i<n){
            if(str[i]==pat[j]){
                j++;
            }
            if(j==m){
                t = i;
                j--;
                while(j>=0){
                    if(str[t]==pat[j])j--;
                    t--;
                }
                t++;
                if(bestLen>i-t){
                    start = t;
                    end = i;
                    bestLen = end-start;
                }
                i = t+1;
                j = 0;
                continue;
            }
            i++;
        }
        return start==-1 ? "" : s1.substring(start,end+1);
    }
}
