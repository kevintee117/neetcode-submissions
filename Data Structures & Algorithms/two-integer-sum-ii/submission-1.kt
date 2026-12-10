class Solution {
    fun twoSum(numbers: IntArray, target: Int): IntArray {
        var low = 0
        var high = numbers.size - 1

        while (low < high) {
            var currTarget = numbers[low] + numbers[high]

            if (currTarget < target) {
                low++
            }
            if (currTarget > target){
                high--

            }
            if(currTarget == target) {
                return intArrayOf(low+1,high+1)
            }
            
        }
        return intArrayOf(0,0)
    }
}
