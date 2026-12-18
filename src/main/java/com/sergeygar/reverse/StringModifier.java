package com.sergeygar.reverse;


public final class StringModifier {

    public static String reverseString(String input) {
        if (input.isEmpty())
            return input;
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
            if (Character.isLetter(temp)) {
                resultArr[left] = resultArr[right];
                resultArr[right] = temp;
                ++left;
                --right;
            }
        }
        return new String(resultArr);
    }

}
