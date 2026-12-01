class Solution {
    public void sortColors(int[] nums) {
        int[] arr=new int[3];
        for(int i=0;i<nums.length;i++)
        {
            arr[nums[i]]++;
        }
        int j=0,i=0;
        while(i<nums.length)
        {
            if(arr[j]==0)
            {
                j++;
            }
            else
            {
                nums[i]=j;
                arr[j]--;
                i++;
            }
        }
        
    }
}