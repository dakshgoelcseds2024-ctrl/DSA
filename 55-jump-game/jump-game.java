
class Solution {
    public boolean canJump(int[] nums) {

        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {

            // Check if current index is reachable
            if (i > maxReach) {
                return false;
            }

            // Update maximum reachable index
            maxReach = Math.max(maxReach, i + nums[i]);

            // Check if last index is reachable
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }

        return true;
    }
}
