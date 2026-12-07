class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen=0;
        int currLen=0;
        HashSet<Character> set=new HashSet<>();
        int left=0,right=0;
        while(right<s.length())
        {
            char ch=s.charAt(right);
            if(!set.contains(ch))
            {
                set.add(ch);
                currLen++;
            }
            else
            {
                maxLen=Math.max(currLen,maxLen);
                while(set.contains(ch))
                {
                    set.remove(s.charAt(left));
                    left++;
                    currLen--;
                }
                if(!set.contains(ch))
                {
                    set.add(ch);
                    currLen++;
                }
                
            }
            right++;
        }
        maxLen=Math.max(currLen,maxLen);
        return maxLen;
    }    
}
