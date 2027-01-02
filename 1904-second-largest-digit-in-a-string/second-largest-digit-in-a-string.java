class Solution {
    public int secondHighest(String s) {
        int largest = -1, secl = -1;
        for(int i = 0; i<s.length(); i++){
            if(Character.isDigit(s.charAt(i))){
                int n = s.charAt(i)-'0';
                if(n>largest){
                    secl = largest;
                    largest = n;
                }
                else if(n<largest && n > secl){
                    secl = n;
                }
            }
        }
        return secl;
    }
}