import java.util.Arrays;

class Solution {
    public int maximumProduct(int[] a) {
        Arrays.sort(a);
        int n = a.length;
        int x = a[n-1]*a[n-2]*a[n-3];
        int y = a[0]*a[1]*a[n-1];
        return Math.max(x,y);
    }
}