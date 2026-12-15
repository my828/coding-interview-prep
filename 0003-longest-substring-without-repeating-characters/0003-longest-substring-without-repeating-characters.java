class Solution {

    public int lengthOfLongestSubstring(String s) {
        Integer[] chars = new Integer[128];

        int l = 0;
        int r = 0;

        int res = 0;
        while (r < s.length()) {
            char c = s.charAt(r);

            Integer index = chars[c];
            if (index != null && index >= l && index < r) {
                l = index + 1;
            }

            res = Math.max(res, r - l + 1);

            chars[c] = r;
            r++;
        }

        return res;
    }
}