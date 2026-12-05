class Solution {
    public int lengthOfLongestSubstring(String s) {
        int sr[]=new int[256];
        int i=0;
        int max=0;
        for(int j=0;j<s.length();j++){
            sr[s.charAt(j)]++;
        while (sr[s.charAt(j)] > 1) {
        sr[s.charAt(i)]--;
                i++;
            }

            max = Math.max(max, j - i + 1);
        }

        return max;
    }
}