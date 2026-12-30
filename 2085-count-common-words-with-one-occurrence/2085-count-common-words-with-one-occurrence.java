class Solution {
    public int countWords(String[] words1, String[] words2) {
        Map<String, Integer> map = new HashMap<>();
        for(String s : words1)
            map.put(s, map.getOrDefault(s, 0)+1);
        for(String s : words2)
        {
            if(map.containsKey(s))
            {
                if(map.get(s) == 1)
                    map.put(s, 0);
                else
                    map.put(s, -1);
            }
        }
        int count = 0;
        for(int i : map.values())
            if(i == 0)
                count++;
        return count;
    }
}