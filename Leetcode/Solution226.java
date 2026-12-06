import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

class Solution226 {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> into = new HashMap<>();  // into.get(b): the starts of the pairs that end with b
        Map<Integer, Integer> exits = new HashMap<>();
        for (int[] p : pairs) {
            into.computeIfAbsent(p[1], k -> new ArrayDeque<>()).push(p[0]);
            exits.merge(p[0], 1, Integer::sum);
        }

        int last = pairs[0][1];  // anything on a cycle
        for (var e : into.entrySet())
            if (e.getValue().size() > exits.getOrDefault(e.getKey(), 0)) {  // more entries than exits
                last = e.getKey();
                break;
            }

        int[][] ans = new int[pairs.length][];
        int n = 0;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(last);
        while (!stack.isEmpty()) {
            Deque<Integer> starts = into.get(stack.peek());
            if (starts != null && !starts.isEmpty()) {
                stack.push(starts.pop());
            } else {
                int a = stack.pop();
                if (!stack.isEmpty())
                    ans[n++] = new int[] {a, stack.peek()};
            }
        }

        return ans;
    }
}




/*  2097. Valid Arrangement of Pairs

You are given a 0-indexed 2D integer array pairs where pairs[i] = [starti, endi]. An arrangement of pairs is valid if for every index i where 1 <= i < pairs.length, we have endi-1 == starti.

Return any valid arrangement of pairs.

Note: The inputs will be generated such that there exists a valid arrangement of pairs.

 

Example 1:

Input: pairs = [[5,1],[4,5],[11,9],[9,4]]
Output: [[11,9],[9,4],[4,5],[5,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 9 == 9 = start1 
end1 = 4 == 4 = start2
end2 = 5 == 5 = start3
Example 2:

Input: pairs = [[1,3],[3,2],[2,1]]
Output: [[1,3],[3,2],[2,1]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 3 == 3 = start1
end1 = 2 == 2 = start2
The arrangements [[2,1],[1,3],[3,2]] and [[3,2],[2,1],[1,3]] are also valid.
Example 3:

Input: pairs = [[1,2],[1,3],[2,1]]
Output: [[1,2],[2,1],[1,3]]
Explanation:
This is a valid arrangement since endi-1 always equals starti.
end0 = 2 == 2 = start1
end1 = 1 == 1 = start2
 

Constraints:

1 <= pairs.length <= 105
pairs[i].length == 2
0 <= starti, endi <= 109
starti != endi
No two pairs are exactly the same.
There exists a valid arrangement of pairs. */