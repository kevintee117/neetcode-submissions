class Solution {
    fun containsNearbyDuplicate(nums: IntArray, k: Int): Boolean {
        for(i in nums.indices) {
            for(j in i + 1 until nums.size) {
                if(nums[i] == nums[j] && abs(i-j) <= k) {
                    return true
                }
            }
        }
        return false
    }
}
