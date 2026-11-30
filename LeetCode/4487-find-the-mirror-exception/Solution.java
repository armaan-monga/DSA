class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }
        for(int i=0;i<nums.length;i++){
            int n=nums[i];
            int newnum=0;
            while(n>0){
                int r=n%10;
                newnum=newnum*10+r;
                n/=10;
            }
            if(!set.contains(newnum))return nums[i];
        }
        return -1;
    }
}