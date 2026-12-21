class Solution{
    public int totalFruit(int[] fruits){
        HashMap<Integer,Integer> h = new HashMap<>();
        int left = 0;
        int max = 0;

        for(int right=0;right<fruits.length;right++){
            h.put(fruits[right],h.getOrDefault(fruits[right],0)+1);

            while(h.size()>2){
                h.put(fruits[left],h.get(fruits[left])-1);

                if(h.get(fruits[left])==0){
                    h.remove(fruits[left]);
                }

                left++;
            }

            max = Math.max(max,right-left+1);
        }

        return max;
    }
}