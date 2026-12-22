import java.util.ArrayDeque;
import java.util.Deque;

class Solution340 {
    private record Group(long value, int count) {}  // how many starts have this value as their max / min

    public long subArrayRanges(int[] nums) {
        long ans = 0, cur = 0;  // cur: the sum of ranges of all subarrays that end here
        Deque<Group> highs = new ArrayDeque<>(), lows = new ArrayDeque<>();
        for (long x : nums) {
            int cnt = 1;
            while (!highs.isEmpty() && highs.peek().value() <= x) {
                Group g = highs.pop();
                cur += (x - g.value()) * g.count();  // for these starts the max grows to x
                cnt += g.count();
            }
            highs.push(new Group(x, cnt));

            cnt = 1;
            while (!lows.isEmpty() && lows.peek().value() >= x) {
                Group g = lows.pop();
                cur += (g.value() - x) * g.count();  // for these starts the min drops to x
                cnt += g.count();
            }
            lows.push(new Group(x, cnt));

            ans += cur;
        }

        return ans;
    }
}




/*  2104. Sum of Subarray Ranges

You are given an integer array nums. The range of a subarray of nums is the difference between the largest and smallest element in the subarray.

Return the sum of all subarray ranges of nums.

A subarray is a contiguous non-empty sequence of elements within an array.

 

Example 1:

Input: nums = [1,2,3]
Output: 4
Explanation: The 6 subarrays of nums are the following:
[1], range = largest - smallest = 1 - 1 = 0 
[2], range = 2 - 2 = 0
[3], range = 3 - 3 = 0
[1,2], range = 2 - 1 = 1
[2,3], range = 3 - 2 = 1
[1,2,3], range = 3 - 1 = 2
So the sum of all ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.
Example 2:

Input: nums = [1,3,3]
Output: 4
Explanation: The 6 subarrays of nums are the following:
[1], range = largest - smallest = 1 - 1 = 0
[3], range = 3 - 3 = 0
[3], range = 3 - 3 = 0
[1,3], range = 3 - 1 = 2
[3,3], range = 3 - 3 = 0
[1,3,3], range = 3 - 1 = 2
So the sum of all ranges is 0 + 0 + 0 + 2 + 0 + 2 = 4.
Example 3:

Input: nums = [4,-2,-3,4,1]
Output: 59
Explanation: The sum of all subarray ranges of nums is 59.
 

Constraints:

1 <= nums.length <= 1000
-109 <= nums[i] <= 109
 

Follow-up: Could you find a solution with O(n) time complexity? */