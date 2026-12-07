class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }
        int start=0,end=s1.length()-1;
        while(end<s2.length())
        {
            int i=0,j=start;
            int[] chars=new int[26];
            while(i<s1.length())
            {
                chars[s1.charAt(i)-'a']++;
                chars[s2.charAt(j)-'a']--;
                i++;
                j++;
            }
            boolean flag=false;
            for(int k=0;k<26;k++)
            {
                if(chars[k]!=0)
                {
                    flag=true;
                    break;
                }
            }
            if(!flag)
            {
                return true;
            }
            start++;
            end++;
        }
        return false;
    }
}