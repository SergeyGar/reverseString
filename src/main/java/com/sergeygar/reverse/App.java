package com.sergeygar.reverse;

import com.sergeygar.reverse.modifier.StringModifier;

public class App {

    public static void main( String[] args )
    {
        String input = "J@va the be$t!123";
        System.out.println(StringModifier.reverseString(input));
    }
}
