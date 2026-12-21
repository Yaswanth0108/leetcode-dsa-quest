class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        HashMap<Character,Integer> h = new HashMap<>();
        HashMap<Character,Integer> h1 = new HashMap<>();
        ArrayList<Integer> res = new ArrayList<>();
        int k = p.length();
        for(char ch:p.toCharArray()){
            h.put(ch,h.getOrDefault(ch,0)+1);
        }
        int i=0;
        for(int j=0;j<s.length();j++){
            char ch = s.charAt(j);
            h1.put(ch,h1.getOrDefault(ch,0)+1);
            if(j-i+1>k){
                char ch1 = s.charAt(i);
                h1.put(ch1,h1.get(ch1)-1);
                if(h1.get(ch1)==0){
                    h1.remove(ch1);
                }
                i++;
            }
            if(j-i+1==k){
                if(h1.equals(h)){
                    res.add(i);
                }
            }
        }
        return res;
    }
}