import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 4. Different Ways to Add Parentheses
// O(n^3 + R) time and O(n^2 + R) space, where n is the expression length
// and R is the total number of results across all computed intervals.
class Task4 {
    static List<Integer> diffWaysToCompute(String expression) {
        return compute(expression, 0, expression.length() - 1, new HashMap<>());
    }

    private static List<Integer> compute(String expression, int start, int end,
                                         Map<Long, List<Integer>> memo) {
        long key = (long) start * expression.length() + end;
        List<Integer> cached = memo.get(key);
        if (cached != null) return cached;

        List<Integer> results = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            char operator = expression.charAt(i);
            if (operator == '+' || operator == '-' || operator == '*') {
                List<Integer> left = compute(expression, start, i - 1, memo);
                List<Integer> right = compute(expression, i + 1, end, memo);
                for (int x : left) {
                    for (int y : right) {
                        results.add(apply(operator, x, y));
                    }
                }
            }
        }

        if (results.isEmpty()) {
            results.add(Integer.parseInt(expression.substring(start, end + 1)));
        }
        memo.put(key, results);
        return results;
    }

    private static int apply(char operator, int x, int y) {
        if (operator == '+') return x + y;
        if (operator == '-') return x - y;
        return x * y;
    }

    public static void main(String[] args) {
        for (String expression : new String[]{"2-1-1", "2*3-4*5", "12"}) {
            List<Integer> results = diffWaysToCompute(expression);
            Collections.sort(results);
            System.out.println(results);
        }
    }
}
