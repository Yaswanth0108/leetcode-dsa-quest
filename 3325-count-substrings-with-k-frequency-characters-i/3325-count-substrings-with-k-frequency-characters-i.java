class Solution{
    public int numberOfSubstrings(String s,int k){
        int[] freq = new int[26];
        int left = 0;
        int count = 0;

        for(int right=0;right<s.length();right++){
            int ch = s.charAt(right)-'a';
            freq[ch]++;

            while(freq[ch]>=k){
                freq[s.charAt(left)-'a']--;
                left++;
            }

            count += left;
        }

        return count;
    }
}