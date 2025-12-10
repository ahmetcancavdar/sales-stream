import java.util.ArrayDeque;
import java.util.Deque;

public class Task2 {

    public static boolean isBalanced(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            } else if (ch == ')' || ch == '}' || ch == ']') {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if (!matches(open, ch)) return false;
            } else {
            }
        }
        return stack.isEmpty();
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
                (open == '{' && close == '}') ||
                (open == '[' && close == ']');
    }

    public static void main(String[] args) {
        String[] tests = {
                "([{}])", "([]{})", "(]", "([)]", "()[{}]([])", "(((", ""
        };
        for (String t : tests) {
            System.out.printf("%-12s -> %s%n", "\"" + t + "\"", isBalanced(t));
        }
    }
}
