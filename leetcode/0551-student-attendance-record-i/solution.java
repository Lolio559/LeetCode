class Solution {
    public boolean checkRecord(String s) {
        int absentCount=0;
        int lateCount=0;
        
        for(int i=0; i<s.length();i++){
            if(s.toCharArray()[i]=='A'){
                absentCount++;
                if(absentCount>=2)
                {return false;}
            }
            
            if(s.contains("LLL")){
                return false;
            }
        }
        return true;
    }
}
