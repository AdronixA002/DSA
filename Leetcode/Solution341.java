class Solution341 {
    private interface Next {
        boolean test(int end, int value);
    }

    private char[] s1, s2;
    private boolean[][][] failed;  // states that lead nowhere

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1.toCharArray();
        this.s2 = s2.toCharArray();
        failed = new boolean[s1.length() + 1][s2.length() + 1][2000];
        return solve(0, 0, 0);
    }

    private boolean isDigit(char[] s, int i) {
        return i < s.length && Character.isDigit(s[i]);
    }

    private boolean anyNumber(char[] s, int i, Next next) {  // tries every number that starts at i
        for (int v = 0; isDigit(s, i);) {
            v = v * 10 + s[i++] - '0';
            if (next.test(i, v))
                return true;
        }
        return false;
    }

    private boolean solve(int i, int j, int d) {  // d > 0: s1 is ahead by d unknown letters, d < 0: s2 is
        if (i == s1.length && j == s2.length)
            return d == 0;
        if (failed[i][j][d + 1000])
            return false;
        failed[i][j][d + 1000] = true;  // a success ends the whole search, so only failures are met again

        if (isDigit(s1, i))
            return anyNumber(s1, i, (k, v) -> solve(k, j, d + v));
        if (isDigit(s2, j))
            return anyNumber(s2, j, (k, v) -> solve(i, k, d - v));
        if (d < 0)
            return i < s1.length && solve(i + 1, j, d + 1);  // a letter of s1 fills an unknown of s2
        if (d > 0)
            return j < s2.length && solve(i, j + 1, d - 1);
        return i < s1.length && j < s2.length && s1[i] == s2[j] && solve(i + 1, j + 1, 0);  // two known letters meet
    }
}




/*  2060. Check if an Original String Exists Given Two Encoded Strings

An original string, consisting of lowercase English letters, can be encoded by the following steps:

Arbitrarily split it into a sequence of some number of non-empty substrings.
Arbitrarily choose some elements (possibly none) of the sequence, and replace each with its length (as a numeric string).
Concatenate the sequence as the encoded string.
For example, one way to encode an original string "abcdefghijklmnop" might be:

Split it as a sequence: ["ab", "cdefghijklmn", "o", "p"].
Choose the second and third elements to be replaced by their lengths, respectively. The sequence becomes ["ab", "12", "1", "p"].
Concatenate the elements of the sequence to get the encoded string: "ab121p".
Given two encoded strings s1 and s2, consisting of lowercase English letters and digits 1-9 (inclusive), return true if there exists an original string that could be encoded as both s1 and s2. Otherwise, return false.

Note: The test cases are generated such that the number of consecutive digits in s1 and s2 does not exceed 3.

 

Example 1:

Input: s1 = "internationalization", s2 = "i18n"
Output: true
Explanation: It is possible that "internationalization" was the original string.
- "internationalization" 
  -> Split:       ["internationalization"]
  -> Do not replace any element
  -> Concatenate:  "internationalization", which is s1.
- "internationalization"
  -> Split:       ["i", "nternationalizatio", "n"]
  -> Replace:     ["i", "18",                 "n"]
  -> Concatenate:  "i18n", which is s2
Example 2:

Input: s1 = "l123e", s2 = "44"
Output: true
Explanation: It is possible that "leetcode" was the original string.
- "leetcode" 
  -> Split:      ["l", "e", "et", "cod", "e"]
  -> Replace:    ["l", "1", "2",  "3",   "e"]
  -> Concatenate: "l123e", which is s1.
- "leetcode" 
  -> Split:      ["leet", "code"]
  -> Replace:    ["4",    "4"]
  -> Concatenate: "44", which is s2.
Example 3:

Input: s1 = "a5b", s2 = "c5b"
Output: false
Explanation: It is impossible.
- The original string encoded as s1 must start with the letter 'a'.
- The original string encoded as s2 must start with the letter 'c'.
 

Constraints:

1 <= s1.length, s2.length <= 40
s1 and s2 consist of digits 1-9 (inclusive), and lowercase English letters only.
The number of consecutive digits in s1 and s2 does not exceed 3. */