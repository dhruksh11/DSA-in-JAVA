class Solution {

    private static boolean isVowel(char ch) {
        return switch (ch) {
            case 'a', 'e', 'i', 'o', 'u',
                 'A', 'E', 'I', 'O', 'U' -> true;
            default -> false;
        };
    }

    public String reverseVowels(String s) {

        StringBuilder sb = new StringBuilder(s);

        int i = 0;
        int j = s.length() - 1;

        while (i < j) {

            if (!isVowel(sb.charAt(i))) {
                i++;
            }
            else if (!isVowel(sb.charAt(j))) {
                j--;
            }
            else {
                char temp = sb.charAt(i);

                sb.setCharAt(i, sb.charAt(j));
                sb.setCharAt(j, temp);

                i++;
                j--;
            }
        }

        return sb.toString();
    }
}