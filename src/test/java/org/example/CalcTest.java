package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalcTest {

    @Test
    void summ() {
        Calc calc = new Calc();
        int result = calc.summ(1, 9);

    }

    @Test
    void subtraction() {Calc calc = new Calc();
        int result = calc.subtraction(9, 4);
    }
}