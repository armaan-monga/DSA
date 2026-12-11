class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n=s.length();
        int m=t.length();
        int[] left=new int[n];
        int[] right=new int[n];
        int j=0;
        for(int i=0;i<n;i++){
            while(j<m && t.charAt(j)!=s.charAt(i)){
                j++;
            }
            if(j==m)left[i]=-1;
            else{
                left[i]=j;
                j++;
            }
        }
        if(n==0 || left[n-1] !=-1)return true;
        j=m-1;
        for(int i=n-1;i>=0;i--){
            while(j>=0 && t.charAt(j)!=s.charAt(i)){
                j--;
            }
            if(j<0){
                right[i]=-1;
            }
            else{
                right[i]=j;
                j--;
            }
        }
        for(int i=0;i<n;i++){
            int l=(i==0) ? -1:left[i-1];
            int r=(i==n-1) ? m : right[i+1];
            if(i>0 && l==-1)continue;
            if(i<n-1 && r==-1)continue;
            if(l<r-1)return true;
        }
        return false;
    }
}