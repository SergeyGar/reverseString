package com.sergeygar.reverse.modifier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class StringModifierTest {

    @Test
    public void reverseString_shouldReverseString_ifContainsString() {
        String input = "J@va the be$t!123";

        String result = StringModifier.reverseString(input);

        assertEquals("t@eb eht av$J!123", result);
    }

    @Test
    public void reverseString_shouldReturnEmptyString_ifEmptyString() {
        String input = "";

        String result = StringModifier.reverseString(input);

        assertEquals("", result);
    }

    @Test
    public void reverseString_shouldReturnSameString_ifSingleLetter() {
        String input = "a";

        String result = StringModifier.reverseString(input);

        assertEquals("a", result);
    }

    @Test
    public void reverseString_shouldReturnSameString_ifNoLetters() {
        String input = "123 !@#";

        String result = StringModifier.reverseString(input);

        assertEquals("123 !@#", result);
    }

    @Test
    public void reverseString_shouldReverseString_ifOnlyLetters() {
        String input = "abcd";

        String result = StringModifier.reverseString(input);

        assertEquals("dcba", result);
    }
}
