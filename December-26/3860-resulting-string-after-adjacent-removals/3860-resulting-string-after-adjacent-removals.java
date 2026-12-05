class Solution {

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (stack.length() > 0) {
                int d = Math.abs(stack.charAt(stack.length() - 1) - c);
                if (d == 1 || d == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }
            stack.append(c);
        }
        return stack.toString();
    }
}