class Solution {
    public int countValidStrings(int n, int k) {
        long mod=1000000007;
        int diff=n-k;
        long ans=26;
        while(n>1){
            if(diff>0){
            ans=(ans*25)%mod;
                diff--;
            }
            else ans=(ans*26)%mod;
            n--;
        }
        return (int)ans;
    }
}