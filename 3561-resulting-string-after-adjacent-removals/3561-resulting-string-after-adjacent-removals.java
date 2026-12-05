class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        StringBuilder str = new StringBuilder();
        for(int i = 0;i < s.length();i++){
            if(st.isEmpty()){
                st.push(s.charAt(i));
            }
            else if(((int)s.charAt(i) == ((int) st.peek() + 1)) || ((int)s.charAt(i) + 1 == st.peek())){
                st.pop();
            }
            else if((s.charAt(i) == 'z' && st.peek() == 'a') || (s.charAt(i) == 'a' && st.peek() == 'z')){
                st.pop();
            }
            else{
                st.push(s.charAt(i));
            }
        }
        while(!st.isEmpty()){
            str.append(st.pop());
        }
        return new StringBuilder(str).reverse().toString();
    }
}