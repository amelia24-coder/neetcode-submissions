class Solution {
    public boolean isPalindrome(String s) {
        String lower = s.toLowerCase();
        String noSpaces = lower.replaceAll(" ", "");
        String n = noSpaces.replaceAll("\\p{Punct}", "");

        int length = n.length();
        int mid = (length / 2) - 1;



        for (int i = 0; i <= mid; i++) {
            if (n.charAt(i) != n.charAt(length - 1 - i)) {
                return false;
            }
        }

        return true;
    }
}
