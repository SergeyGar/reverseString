package com.sergeygar.reverse.modifier;


public final class StringModifier {

    public static String reverseString(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }
        char[] resultArr = input.toCharArray();
        int left = 0, right = resultArr.length - 1;
        while (left < right) {
            if (!Character.isLetter(resultArr[left])) {
                ++left;
                continue;
            }
            if (!Character.isLetter(resultArr[right])) {
                --right;
                continue;
            }
            char temp = resultArr[left];
            resultArr[left] = resultArr[right];
            resultArr[right] = temp;
            ++left;
            --right;

        }
        return new String(resultArr);
    }

}
