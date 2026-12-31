class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // 1. Mark all intervals illuminated by existing working bulbs
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                if (right + 1 < n) {
                    diff[right + 1]--;
                }
            }
        }

        // 2. Sweep left-to-right and greedily add radius-1 bulbs for dark gaps
        int ans = 0;
        int active = 0;
        int coveredUntil = -1; // Last index covered by an additional bulb we placed

        for (int i = 0; i < n; i++) {
            active += diff[i];

            // If position i is neither lit by an existing bulb nor by a newly added bulb
            if (active == 0 && i > coveredUntil) {
                ans++;
                // Placing a bulb at min(n - 1, i + 1) covers [i, i + 2]
                coveredUntil = i + 2;
            }
        }

        return ans;
    }
}