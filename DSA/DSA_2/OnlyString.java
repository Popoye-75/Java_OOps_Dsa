public class OnlyString {
    // /* Question 1 --> Check wheather it is palindrome or not */
    public static boolean isPalindrome(String str) {
        String newStr = str.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < newStr.length(); i++) {
            char ch = newStr.charAt(i);
            if (ch != ' ') {
                sb.append(ch);
            }
        }

        int left = 0, right = sb.length() - 1;
        while (left < right) {
            if (sb.charAt(left) != sb.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        // /* Question 1 --> Check wheather it is palindrome or not */
        String str = "RaCe car";
        String result = isPalindrome(str) ? "String is palindrome" : "Not a palindrome";
        System.out.println(result);
    }
}
