package com.example.utils;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;


class UtilitiesTest {

    @Test
    void testIsPrime1() {
        assertTrue(Utilities.isPrime(13));
    }

    @Test
    void testIsPrime2() {
        assertFalse(Utilities.isPrime(18));
    }

    @Test
    void testIsEven1() {
        assertFalse(Utilities.isEven(19));
    }

    @Test
    void testIsEven2() {
        assertTrue(Utilities.isEven(80));
    }
}
