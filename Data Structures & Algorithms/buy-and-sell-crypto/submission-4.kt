class Solution {
    fun maxProfit(prices: IntArray): Int {
        var left = 0
        var right = 1
        var res = 0
        while(right < prices.size) {
            if (prices[right] > prices[left]) {
                res = maxOf(prices[right]- prices[left], res)
            } else {
                left = right
            }
            right ++
        }
        return res
    }
}
