class Solution {
    public int lengthOfLongestSubstring(String s) {
        int max = 0;
        int l=0,r=0;
        HashSet<Character> hs = new HashSet<>();
        while(r<s.length()){
            char ch = s.charAt(r);
            while(hs.contains(ch)){
                hs.remove(s.charAt(l));
                l++;
            }
            hs.add(ch);
            max = Math.max(r-l+1,max);
            r++;
        }
        return max;
    }
}