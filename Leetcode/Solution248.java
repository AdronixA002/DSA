class Solution248 {
    public int minLights(int[] lights) {
        int ans = 0, count = 0, n = lights.length;

        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int min = Math.max(0, i-lights[i]);
                int max = Math.min(n-1, i+lights[i]);

                if(min == 0 && max == n-1) return 0;


                if(count>0){
                    count -= i-min;
                    ans += (int)Math.floor(count/3)+(count%3>0? 1 : 0);
                }

                count = 0;
                count -= max-i;
            }else{
                count++;
            }
        }

        if(count>0){
            ans += (int)Math.floor(count/3)+(count%3>0? 1 : 0);
        }
        
        return ans;
    }
}




/*  TLE

    class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        boolean[] ref = new boolean[n];

        for(int i = 0; i<n; i++){
            if(lights[i]>0){
                Arrays.fill(ref, Math.max(0, i-lights[i]), Math.min(n-1, i+lights[i])+1, true);
            }
        }

        byte count = 0;
        int ans = 0;

        for(int i=0;i<n;i++){
            if((ref[i] && count>0) || count==3){
                ans++;
                count = 0;
            }
            if(!ref[i]){
                count++;
            }
        }

        return count>0 ? ans+1 : ans;
    }
}*/


/*  3964. Minimum Lights to Illuminate a Road

You are given an integer array lights of length n, representing positions 0 through n - 1 on a road.

For each position i:

If lights[i] = v, where v > 0, there is a working bulb at position i that illuminates every position from max(0, i - v) to min(n - 1, i + v), inclusive.
If lights[i] = 0, there is no working bulb at position i.
A position is visible if it is illuminated by at least one working bulb.

You may install additional bulbs at any positions. Each additional bulb installed at position j illuminates positions from max(0, j - 1) to min(n - 1, j + 1), inclusive.

Return the minimum number of additional bulbs required to make every position on the road visible.

 

Example 1:

Input: lights = [0,0,0,0]

Output: 2

Explanation:

One optimal placement is:

Install an additional bulb at position 1, illuminating positions [0, 1, 2].
Install an additional bulb at position 3, illuminating positions [2, 3].
Therefore, the minimum number of additional bulbs required is 2.

Example 2:

Input: lights = [0,0,0,2,0]

Output: 1

Explanation:

Since lights[3] = 2, the working bulb at position 3 illuminates positions [1, 2, 3, 4].
Installing an additional bulb at position 1 illuminates positions [0, 1, 2], making every position visible.
Therefore, the minimum number of additional bulbs required is 1.
 

Constraints:

1 <= n == lights.length <= 105
0 <= lights[i] <= n */