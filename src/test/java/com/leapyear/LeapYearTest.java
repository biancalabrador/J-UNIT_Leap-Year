package com.leapyear;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LeapYearTest {

    @Test
    void divisibleBy400IsLeapYear() {
        assertTrue(new LeapYear(2000).isLeapYear());
    }

    @Test
    void divisibleBy100ButNot400IsNotLeapYear() {
        assertFalse(new LeapYear(1900).isLeapYear());
    }

    @Test
    void divisibleBy4ButNot100IsLeapYear() {
        assertTrue(new LeapYear(2016).isLeapYear());
    }

    @Test
    void notDivisibleBy4IsNotLeapYear() {
        assertFalse(new LeapYear(2017).isLeapYear());
    }

    @Test
    void negativeYearThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new LeapYear(-1).isLeapYear());
    }
}
