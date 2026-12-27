class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder str = new StringBuilder();
        int l1 = word1.length();
        int l2 = word2.length();
        int len = Math.min(l1,l2);
        int i = 0;
        for(i = 0; i<len ; i++){
            str.append(word1.charAt(i));
            str.append(word2.charAt(i));
        }
        if(l1>i) str.append(word1.substring(i,l1));
        else str.append(word2.substring(i,l2));
        String str1 = str.toString();
        return str1;
    }
}