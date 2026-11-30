package com.example.calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Ignore;
import org.junit.Test;

public class CalculatorEngineTest {

    // 5 + 3 = 8
    @Test
    public void simpleAddition() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('5');
        e.inputOperator('+');
        e.inputDigit('3');
        e.inputEquals();
        assertEquals("8", e.getCurrentEntry());
    }

    // 5 + 3 + 2 = 10  (the second + calculates 5 + 3 = 8 first)
    @Test
    public void chainedAddition() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('5');
        e.inputOperator('+');
        e.inputDigit('3');
        e.inputOperator('+');
        e.inputDigit('2');
        e.inputEquals();
        assertEquals("10", e.getCurrentEntry());
    }

    // 9 - 4 * 2 = 10  (step by step: 9 - 4 = 5, then 5 * 2 = 10; NOT 1)
    @Test
    public void stepByStepNotPrecedence() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('9');
        e.inputOperator('-');
        e.inputDigit('4');
        e.inputOperator('*');
        e.inputDigit('2');
        e.inputEquals();
        assertEquals("10", e.getCurrentEntry());
    }

    // 5 + 3 CE 4 = 9  (CE removes only the 3; the 5 and + are kept)
    @Test
    public void clearEntryKeepsOperator() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('5');
        e.inputOperator('+');
        e.inputDigit('3');
        e.clearEntry();
        e.inputDigit('4');
        e.inputEquals();
        assertEquals("9", e.getCurrentEntry());
    }

    // 0.5 + 0.5 = 1  (formatResult shows 1.0 as "1")
    @Test
    public void decimalsAddUp() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('0');
        e.inputDecimal();
        e.inputDigit('5');
        e.inputOperator('+');
        e.inputDigit('0');
        e.inputDecimal();
        e.inputDigit('5');
        e.inputEquals();
        assertEquals("1", e.getCurrentEntry());
    }

    // 5 + * 3 = 15  (pressing * right after + swaps the operator)
    @Test
    public void doubleOperatorSwaps() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('5');
        e.inputOperator('+');
        e.inputOperator('*');
        e.inputDigit('3');
        e.inputEquals();
        assertEquals("15", e.getCurrentEntry());
    }

    // 0 0 7 shows "7", not "007"  (no = here: checks the entry while typing)
    @Test
    public void leadingZeroReplaced() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('0');
        e.inputDigit('0');
        e.inputDigit('7');
        assertEquals("7", e.getCurrentEntry());
    }

    // Known bug: double gives 0.30000000000000004 -> fix in milestone 7
    @Ignore("fix in milestone 7: rounding for display")
    @Test
    public void floatingPointNoise() {
        CalculatorEngine e = new CalculatorEngine();
        e.inputDigit('0');
        e.inputDecimal();
        e.inputDigit('1');
        e.inputOperator('+');
        e.inputDigit('0');
        e.inputDecimal();
        e.inputDigit('2');
        e.inputEquals();
        assertEquals("0.3", e.getCurrentEntry());
    }
}