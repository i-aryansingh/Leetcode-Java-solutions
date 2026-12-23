class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String first = strs[0];
        String last = strs[strs.length - 1];
        String result = "";

        for ( int i = 0; i<first.length(); i++){
            if( i>=last.length() || first.charAt(i) != last.charAt(i)){
                break;
            }
            result = result + first.charAt(i);
        }
        return result;
    }
}