class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set=new HashSet<>();
        if(nums.length==0)return 0;
        for(int num:nums){
            set.add(num);
        }
        int ans=1;
        for(int num:set){
            if(!set.contains(num-1)){
                int count=1;
                int curr=num;
                while(set.contains(curr+1)){
                    count++;
                    curr++;
                    ans=Math.max(ans,count);
                }
            }
        }
        return ans;
    }
}