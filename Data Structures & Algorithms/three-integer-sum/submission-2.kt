class Solution {
    fun threeSum(nums: IntArray): List<List<Int>> {
        //time complexity is O(n^2)

        var res = mutableListOf<List<Int>>()
        //sort to help easily get rid of duplicates
        nums.sort()
        //loop through each possible output for 'a' in 'a + b + c = 0'
        for(i in nums.indices) {
            var a = nums[i]
            //since the array is sorted, if a is greater than 0, all the remaining numbers are positive and we should have our answer
            if (a > 0) {
                break
            }
            //skip duplicate values for the first number
            if(i > 0 && a == nums[i-1]) {
                continue
            }
            var l = i + 1
            var r = nums.size -1

            while(l < r) {
                //calculate the current 3Sum
                var threeSum = a + nums[l] + nums[r]
                //increment or decrement if value is too low or high
                if (threeSum > 0) {
                    r--
                }
                if (threeSum < 0) {
                    l++
                }
                 if (threeSum == 0) {
                    //add triplet to result and move pointers inward since they are accounted for
                    res.add(listOf(a,nums[l],nums[r]))
                    l++
                    r--
                    //skip duplicates of left pointer
                    while (l < r && nums[l] == nums[l - 1]) {
                            l++
                    }
                }
            }
        }
        return res
    }
}
