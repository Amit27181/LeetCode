class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int prevSubarrayLen = 0;
        int maxLen = 1;
        int i = 0;
        while (i<n) {
            int j = i;
            while (j+1 < n && nums[j] <= nums[j+1]) 
                j++;
            int len = j - i + 1;
            maxLen = Math.max(maxLen, Math.min(len+1,n));
            if (i>=2) {
                boolean canChangePrev = nums[i-2] <= nums[i];
                boolean canChangeCurr = i+1<n && nums[i-1] <= nums[i+1];
                if (canChangePrev || canChangeCurr) {
                    maxLen = Math.max(maxLen, len + prevSubarrayLen);
                }
            }
            prevSubarrayLen = len;
            i = j+1;
        }

        return maxLen;
    }
}