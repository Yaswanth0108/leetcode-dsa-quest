class Solution{
    public int longestSubstring(String s,int k){
        int max = 0;
        for(int t=1;t<=26;t++){
            int[] freq = new int[26];
            int left = 0;
            int unique = 0;
            int count = 0;
            for(int right=0;right<s.length();right++){
                int ch = s.charAt(right)-'a';
                if(freq[ch]==0){
                    unique++;
                }
                freq[ch]++;
                if(freq[ch]==k){
                    count++;
                }
                while(unique>t){
                    int c = s.charAt(left)-'a';
                    if(freq[c]==k){
                        count--;
                    }
                    freq[c]--;
                    if(freq[c]==0){
                        unique--;
                    }
                    left++;
                }
                if(unique==t && unique==count){
                    max = Math.max(max,right-left+1);
                }
            }
        }
        return max;
    }
}