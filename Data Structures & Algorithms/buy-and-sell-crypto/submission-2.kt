class Solution {
    fun maxProfit(prices: IntArray): Int {
        //brute force solution

        var res = 0
        for (i in 0 until prices.size) {
            for (j in (i + 1) until prices.size) {
                var profit = prices[j] - prices[i]
                if (prices[j] > prices[i] && profit > res){
                    res = profit
                }
            }
        }
        return res
        
    }
}
