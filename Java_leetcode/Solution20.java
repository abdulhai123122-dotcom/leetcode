//#65. Valid Number
class Solution {
    public boolean isNumber(String s) {
        boolean seenDigit = false;
        boolean seenDot = false;
        boolean seenE = false;

        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);

            if (Character.isDigit(curr)) {
                seenDigit = true;
            } else if (curr == '+' || curr == '-') {
                // A sign can only appear at the start index 0 or immediately after an 'e'/'E'
                if (i > 0 && s.charAt(i - 1) != 'e' && s.charAt(i - 1) != 'E') {
                    return false;
                }
            } else if (curr == '.') {
                // A dot cannot appear if another dot or an exponent 'e'/'E' has already been seen
                if (seenDot || seenE) {
                    return false;
                }
                seenDot = true;
            } else if (curr == 'e' || curr == 'E') {
                // An exponent cannot appear if another exponent has been seen or if no digits came before it
                if (seenE || !seenDigit) {
                    return false;
                }
                seenE = true;
                seenDigit = false; // Reset to ensure there are digits following the exponent
            } else {
                // Any other characters (like alphabets or special signs) are invalid
                return false;
            }
        }

        // The string is valid only if it successfully finishes with a trailing valid digit
        return seenDigit;
    }
}