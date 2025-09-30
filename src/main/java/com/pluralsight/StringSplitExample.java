package com.pluralsight;

import java.util.regex.Pattern;

public class StringSplitExample {
    public static void main(String[] args) {


        String input = "Dallas|Ft. Worth|Austin";

        // cities is an array containing 3 strings
        // [0] is Dallas, [1] is Ft. Worth, [2] is Austin
        //        Alternatively we could have coded the following. The Pattern.quote() method
        //        returns a regular expression for the pipe.
        String[] cities = input.split(Pattern.quote("|"));
        System.out.println(cities[1]);


    }
}
