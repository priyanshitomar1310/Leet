class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int start=0,end=k-1;
        double avg=0,maxAvg=Integer.MIN_VALUE;
        int prefix=0;
        for(int i=0;i<k;i++)
        {
            prefix+=nums[i];
        }
        avg=(double)(prefix)/k;
        while(end<nums.length-1)
        {
            maxAvg=Math.max(avg,maxAvg);
            prefix=prefix-nums[start]+nums[end+1];
            avg=(double)(prefix)/k;
            start++;
            end++;
        }
        maxAvg=Math.max(avg,maxAvg);
        return maxAvg;
    }
}