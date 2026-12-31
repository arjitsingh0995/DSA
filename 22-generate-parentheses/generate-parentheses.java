class Solution {
    public void generate(List<String> str, int n , int open, int close, String s){
        if(s.length() == 2*n) {
            str.add(s);
            return;
        }
        if(open<n){
            generate(str,n,open+1,close,s+'(');
        }
        if(close<open){
            generate(str,n,open,close+1,s+')');
        }

    }
    public List<String> generateParenthesis(int n) {
        List<String> str = new ArrayList<>();
        generate(str,n,0,0,"");
        return str;
    }
}