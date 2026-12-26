class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];
        for (int b : bulbs) freq[b]++;

        List<Integer> ans = new ArrayList<>();
        for (int i = 1; i <= 100; i++)
            if (freq[i] % 2 == 1) ans.add(i);

        return ans;
    }
}