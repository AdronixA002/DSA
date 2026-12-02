import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

class DSU {
    private final int[] parent, rank;

    DSU(int n) {
        parent = IntStream.range(0, n).toArray();
        rank = new int[n];
    }

    int find(int x) {
        while (parent[x] != x) x = parent[x] = parent[parent[x]];
        return x;
    }

    void union(int x, int y) {
        x = find(x);
        y = find(y);
        if (x == y) return;
        if (rank[x] < rank[y]) {
            int t = x;
            x = y;
            y = t;
        }
        parent[y] = x;  // lower tree goes under the higher one
        if (rank[x] == rank[y]) rank[x]++;
    }
}

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);
        for (List<Integer> pair : pairs) dsu.union(pair.get(0), pair.get(1));

        int[] root = IntStream.range(0, n).map(dsu::find).toArray();  // root[i]: the root of i's group
        StringBuilder[] letters = new StringBuilder[n];  // letters[root]: the letters of its group
        for (int i = 0; i < n; i++) {
            if (letters[root[i]] == null) letters[root[i]] = new StringBuilder();
            letters[root[i]].append(s.charAt(i));
        }
        for (StringBuilder chars : letters) {
            if (chars == null) continue;
            char[] sorted = chars.toString().toCharArray();
            Arrays.sort(sorted);
            chars.setLength(0);
            chars.append(sorted).reverse();  // the smallest letter ends on top
        }
        StringBuilder result = new StringBuilder(n);
        for (int r : root) {
            StringBuilder chars = letters[r];
            result.append(chars.charAt(chars.length() - 1));
            chars.setLength(chars.length() - 1);
        }
        return result.toString();
    }
}


/*  1202. Smallest String With Swaps

You are given a string s, and an array of pairs of indices in the string pairs where pairs[i] = [a, b] indicates 2 indices(0-indexed) of the string.

You can swap the characters at any pair of indices in the given pairs any number of times.

Return the lexicographically smallest string that s can be changed to after using the swaps.

 

Example 1:

Input: s = "dcab", pairs = [[0,3],[1,2]]
Output: "bacd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[1] and s[2], s = "bacd"
Example 2:

Input: s = "dcab", pairs = [[0,3],[1,2],[0,2]]
Output: "abcd"
Explaination: 
Swap s[0] and s[3], s = "bcad"
Swap s[0] and s[2], s = "acbd"
Swap s[1] and s[2], s = "abcd"
Example 3:

Input: s = "cba", pairs = [[0,1],[1,2]]
Output: "abc"
Explaination: 
Swap s[0] and s[1], s = "bca"
Swap s[1] and s[2], s = "bac"
Swap s[0] and s[1], s = "abc"
 

Constraints:

1 <= s.length <= 10^5
0 <= pairs.length <= 10^5
0 <= pairs[i][0], pairs[i][1] < s.length
s only contains lower case English letters. */