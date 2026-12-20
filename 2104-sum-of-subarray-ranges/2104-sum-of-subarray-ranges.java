class Solution {
    public long subArrayRanges(int[] nums) {
        long ans = 0;
        for (int i = 0; i < nums.length; i++) {
            long low = nums[i], hi = nums[i];
            for (int j = i + 1; j < nums.length; j++) {
                low = Math.min(low, nums[j]);
                hi = Math.max(hi, nums[j]);
                ans += hi - low;
            }
        }
        return ans;
    }
}