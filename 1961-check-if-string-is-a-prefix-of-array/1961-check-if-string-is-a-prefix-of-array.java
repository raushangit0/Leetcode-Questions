class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();
        for(String word : words)
        {
            int m = word.length();
            if(i+ m > n)
                return false;
            for(int j = 0; j < m; j++)
            {
                if(s.charAt(i+j) != word.charAt(j))
                    return false;
            }
            i += m;
            if(i == n)
                return true;
        }
        return false;
    }
}