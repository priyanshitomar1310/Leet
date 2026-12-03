class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)
        {
            return 0;
        }
        int currLen=1,maxLen=0;
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums)
        {
            set.add(num);
        }
        for(int num:set)
        {
            if(!set.contains(num-1))
            {
                int curr=num;
                currLen=1;
                while(set.contains(curr+1))
                {
                    curr++;
                    currLen++;
                }
                maxLen=Math.max(currLen,maxLen);
            }
            
        }
        return maxLen;
    }
}