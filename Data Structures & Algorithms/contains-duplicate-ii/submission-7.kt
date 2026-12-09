class Solution {
    fun containsNearbyDuplicate(nums: IntArray, k: Int): Boolean {
        val hashMap = mutableMapOf<Int,Int>()

        for(i in nums.indices) {
            if(hashMap.containsKey(nums[i]) 
            && i - hashMap[nums[i]]!! <= k) {
                return true
            }
            hashMap[nums[i]] = i
        }
        return false

    }
}
