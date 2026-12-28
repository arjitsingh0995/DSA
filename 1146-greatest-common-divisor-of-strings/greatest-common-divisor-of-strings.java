class Solution {
    public String gcdOfStrings(String str1, String str2) {
       String ans = "";
       if(!(str1+str2).equals(str2+str1)) return ans;
       int gcdlen = gcd(str1.length(), str2.length());
       return str1.substring(0,gcdlen);
    }
    private int gcd(int a, int b ){
        while(b!=0){
            int temp = b;
            b = a%b;
            a = temp;
        }
        return a;
    }
}