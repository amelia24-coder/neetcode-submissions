class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        if(s.length() % 2 == 0) {
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == '(' || c == '{' || c == '[') {
                    st.push(s.charAt(i));
                }
                else {
                    if (st.isEmpty()) {
                        return false;
                    }
                    if (c == '}') {
                        char result = st.pop();
                        if (result != '{') {
                            return false;
                        }
                    }
                    else if (c == ']') {
                        char result = st.pop();
                        if (result != '[') {
                            return false;
                        }
                    }
                    if (c == ')') {
                        char result = st.pop();
                        if (result != '(') {
                            return false;
                        }
                    }
                }
            }
        }
        else {
            return false;
        }

        if (st.isEmpty()) {
            return true;
        }
        return false;
    }
}
