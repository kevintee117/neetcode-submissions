class Solution {
    fun isPalindrome(s: String): Boolean {
        //two pointer solution
        var l = 0
        var r = s.length -1
        while(l < r) {
            println("first run left character ${s[l]}")
            println("first run right character ${s[r]}")

            while(l < r && !s[l].isLetterOrDigit()) {
                l++
            }
            while(r > l && !s[r].isLetterOrDigit()) {
                r--
            }
            println("after check left character ${s[l]}")
            println("after check right character ${s[r]}")
            if(s[l].lowercaseChar() != s[r].lowercaseChar()) {
                return false
            }
            l++
            r--
        }
        return true
    }
}
