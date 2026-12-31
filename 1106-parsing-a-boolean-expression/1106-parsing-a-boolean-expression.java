class Solution {
    public boolean parseBoolExpr(String expression) {
        Stack<Character> st = new Stack<>();
        for (char ch : expression.toCharArray()) {
            if (ch == ',') {
                continue;
            }
            if (ch != ')') {
                st.push(ch);
            }
            else {
                int trueCount = 0;
                int falseCount = 0;
                while (st.peek() != '(') {

                    char curr = st.pop();

                    if (curr == 't') {
                        trueCount++;
                    } else {
                        falseCount++;
                    }
                }
                st.pop();
                char operator = st.pop();

                if (operator == '&') {
                    st.push(falseCount > 0 ? 'f' : 't');
                } else if (operator == '|') {
                    st.push(trueCount > 0 ? 't' : 'f');
                } else if (operator == '!') {
                    st.push(trueCount > 0 ? 'f' : 't');
                }
            }
        }
        return st.peek() == 't';
    }
}