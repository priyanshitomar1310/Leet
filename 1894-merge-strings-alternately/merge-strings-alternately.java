class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder s=new StringBuilder("");
        int i=0,j=0;
        int count=0;
        while(i<word1.length() && j<word2.length())
        {
            if(count%2==0)
            {
                s.append(word1.charAt(i));
                i++;
            }
            else
            {
                s.append(word2.charAt(j));
                j++;
            }
            count++;
        }
        while(i<word1.length())
        {
            s.append(word1.charAt(i));
            i++;
        }
        while(j<word2.length())
        {
            s.append(word2.charAt(j));
            j++;
        }
        return s.toString();
    }
}