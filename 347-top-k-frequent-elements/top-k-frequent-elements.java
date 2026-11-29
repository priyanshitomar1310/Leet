class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Integer>[] list = new List[nums.length + 1];
        for(int key:map.keySet())
        {
            int freq=map.get(key);
            if(list[freq]==null)
            {
                list[freq]=new ArrayList<>(); 
            }
            list[freq].add(key);
        }
        int[] ans = new int[k];
        int count = 0;
        for(int i=list.length-1;i>=0;i--)
        {
            if(list[i]==null)
            {
                continue;
            }
            for(int e:list[i])
            {
                ans[count]=e;
                count++;
                if(count==k)
                {
                    return ans;
                }
            }
        }
        return ans;
    }
}