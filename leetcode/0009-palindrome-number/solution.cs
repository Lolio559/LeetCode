public class Solution {
    public bool IsPalindrome(int x) {
        string z=x.ToString();
        char[] y = z.ToCharArray();
        char[] w = (char[])y.Clone(); 
        Array.Reverse(w);

        if(y.SequenceEqual(w)){
            return true;
        }
        return false;
    }
}
