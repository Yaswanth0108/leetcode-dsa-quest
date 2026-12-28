class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n=nums.length;
        long[] a=new long[n+1];
        for(int r=0;r<n;r++){
            a[r+1]=a[r]+nums[r];
        }
        int[] q=new int[n+1];
        int i=0,j=0;
        int ans=Integer.MAX_VALUE;
        for(int r=0;r<=n;r++){
            while(i<j&&a[r]-a[q[i]]>=k){
                ans=Math.min(ans,r-q[i]);
                i++;
            }
            while(i<j&&a[r]<=a[q[j-1]]){
                j--;
            }
            q[j++]=r;
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}
