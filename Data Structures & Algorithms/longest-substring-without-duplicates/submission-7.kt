class Solution {
    fun lengthOfLongestSubstring(s: String): Int {
        var uniqueChars = HashSet<Char>()
        var left = 0
        var res = 0
        
        for(r in s.indices) {
            while(s[r] in uniqueChars) {
                uniqueChars.remove(s[left])
                left++
            }
            uniqueChars.add(s[r])
            res = maxOf(res, r- left +1)
        }
        return res
    }
}
