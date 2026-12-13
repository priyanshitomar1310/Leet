class Solution {
    public String replaceDigits(String s) {
        StringBuilder str=new StringBuilder(s);
        for(int i=1;i<s.length();i=i+2)
        {
            char ch=(char)(str.charAt(i-1)+(str.charAt(i)-'0'));
            str.setCharAt(i,ch);
        } 
        return str.toString();
    }
}