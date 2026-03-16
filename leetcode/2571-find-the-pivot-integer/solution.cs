public class Solution {
    public int PivotInteger(int n) {
        for(int i=1;i<=n;i++){
          if((1+i)*(i/2.0) == ((1+n)*(n/2.0))-((i-1)*(i/2.0)) ){
            return i;
          }
        }
        return -1;
    }
}
