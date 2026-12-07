class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int minLen=Integer.MAX_VALUE;
        int left=0,right=0;
        int sum=0;
        while(right<nums.length)
        {
            sum+=nums[right];
            if(sum>=target)
            {
                while(sum>=target)
                {
                    minLen=Math.min(minLen,right-left+1);
                    sum=sum-nums[left];
                    left++;
                }
            }
            right++;
        }
        return minLen == Integer.MAX_VALUE ? 0 : minLen;
    }
}