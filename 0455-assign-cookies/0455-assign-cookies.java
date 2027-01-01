class Solution {
    public int findContentChildren(int[] g, int[] c) {
        Arrays.sort(g);
        Arrays.sort(c);
        int n = g.length;
        int m = c.length;
        int i=0,j=0;
        while(i<n&&j<m){
            if(g[i]<=c[j]){
                i++;
            }
            j++;
        }
        return i;
    }
}