class Solution {
    public long removeZeros(long n) {
        long s = n;
        ArrayList<Long> ans = new ArrayList<>();
        int i=0;
        while(s>0){
            long x = s%10;
            if(x!=0){
                    ans.add(x);
            }
            s = s/10;
        }
        Collections.reverse(ans);
        long res = 0;
for(long p : ans){
    res = res*10  + p;
}
return res;
    }
}