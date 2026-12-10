class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int num1=operations[i][0];
            int num2=operations[i][1];
            int x=map.get(num1);
            nums[x]=num2;
            map.remove(num1);
            map.put(num2,x);
        }
        return nums;
    }
}