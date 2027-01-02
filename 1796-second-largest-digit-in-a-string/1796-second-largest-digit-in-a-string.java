class Solution {
    public int secondHighest(String s) {
        int max = -1, secMax = -1;
        for(char ch : s.toCharArray())
        {
            if(ch >= '0' && ch <= '9')
            {
                int dig = ch - '0';
                if(dig > max)
                {
                    secMax = max;
                    max = dig;
                }
                else if(dig < max && dig > secMax)
                    secMax = dig;
            }
            
        }
        return secMax;
    }
}