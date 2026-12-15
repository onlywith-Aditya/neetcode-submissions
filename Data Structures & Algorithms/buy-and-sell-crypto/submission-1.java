class Solution {
    public int maxProfit(int[] prices) {
        int left = 0;        // buy day (left edge of window)
        int maxProfit = 0;

        for (int right = 1; right < prices.length; right++) {  // sell day (right edge)
            if (prices[right] < prices[left]) {
                // Cheaper buy day found → slide left edge to right
                left = right;
            } else {
                // Valid window [left..right] → compute profit
                maxProfit = Math.max(maxProfit, prices[right] - prices[left]);
            }
        }

        return maxProfit;
    }
}