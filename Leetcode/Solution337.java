import java.util.Arrays;

class Solution337 {
    public int longestArithmetic(int[] nums) {
        int n = nums.length, m = n + 1;
        double[] d = new double[m];
        d[0] = d[n] = Double.NaN;  // sentinels
        for (int j = 1; j < n; j++)
            d[j] = nums[j] - nums[j - 1];

        int[] left = new int[m], right = new int[m];
        Arrays.fill(left, 1);
        Arrays.fill(right, 1);
        for (int j = 1; j < m; j++)
            if (d[j] == d[j - 1])
                left[j] = left[j - 1] + 1;
        for (int j = m - 2; j >= 0; j--)
            if (d[j] == d[j + 1])
                right[j] = right[j + 1] + 1;

        int ans = Arrays.stream(left).max().getAsInt() + 1;  // a run and one free difference
        for (int j = 1; j < m - 2; j++) {
            double s = d[j] + d[j + 1];  // j replaced: both difs become s / 2
            int l = 2 * d[j - 1] == s ? left[j - 1] : 0;
            int r = 2 * d[j + 2] == s ? right[j + 2] : 0;
            ans = Math.max(ans, l + 2 + r);
        }

        return Math.min(ans, n - 1) + 1;
    }
}




/*  3872. Longest Arithmetic Sequence After Changing At Most One Element

You are given an integer array nums.

A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.

You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.

Return an integer denoting the maximum length of the arithmetic subarray you can select.

 

Example 1:

Input: nums = [9,7,5,10,1]

Output: 5

Explanation:

Replace nums[3] = 10 with 3. The array becomes [9, 7, 5, 3, 1].
Select the subarray [9, 7, 5, 3, 1], which is arithmetic because consecutive elements have a common difference of -2.
Example 2:

Input: nums = [1,2,6,7]

Output: 3

Explanation:

Replace nums[0] = 1 with -2. The array becomes [-2, 2, 6, 7].
Select the subarray [-2, 2, 6, 7], which is arithmetic because consecutive elements have a common difference of 4.
 

Constraints:

4 <= nums.length <= 105
1 <= nums[i] <= 105 */