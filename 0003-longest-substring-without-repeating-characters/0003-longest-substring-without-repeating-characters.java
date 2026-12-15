/**
KEY POINTS: 
Window shrinking.
    IF
    1. index != null: c has been seen before. If it hasn't, there's nothing to fix.
    2. index >= l: that earlier copy is still inside the current window [l, r]. This is the important part. 
    Then l = index + 1 jumps the window start to just after the duplicate. 

EXTRA CREDIT: 
Space optimization
    Use hashtable if don't know input constraints.
    Optimize by array:
        int[26] for Letters 'a' - 'z' or 'A' - 'Z'
        int[128] for ASCII
        int[256] for Extended ASCII
 */
class Solution {
    public int lengthOfLongestSubstring(String s) {
        Integer[] chars = new Integer[128];
        int l = 0;
        int r = 0;
        int res = 0;

        while (r < s.length()) {
            char c = s.charAt(r);

            // get current char's previous index
            Integer index = chars[c];
            // window shrinking
            if (index != null && index >= l) {
                l = index + 1;
            }

            // recalculate result
            res = Math.max(res, r - l + 1);

            // update current char's index
            chars[c] = r;

            // window expanding
            r++;
        }

        return res;
    }
}

// Time: O(n), Space: O(1)