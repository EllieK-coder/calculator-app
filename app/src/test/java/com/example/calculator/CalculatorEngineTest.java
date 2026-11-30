package com.example.calculator;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class CalculatorEngineTest {

    // Helper: press a sequence of keys written as text, e.g. "5+3=".
    // Digits, '.', '+', '-', '*', '/', '=' ; 'c' = CE, 'C' = C, 's' = +/-
    private CalculatorEngine press(String keys) {
        CalculatorEngine e = new CalculatorEngine();
        for (char k : keys.toCharArray()) {
            if (Character.isDigit(k)) {
                e.inputDigit(k);
            } else if (k == '.') {
                e.inputDecimal();
            } else if (k == '=') {
                e.inputEquals();
            } else if (k == 'c') {
                e.clearEntry();
            } else if (k == 'C') {
                e.clear();
            } else if (k == 's') {
                e.toggleSign();
            } else {
                e.inputOperator(k);
            }
        }
        return e;
    }

    // ---------- Milestone 5: basic behaviour ----------

    @Test
    public void simpleAddition() {
        assertEquals("8", press("5+3=").getCurrentEntry());
    }

    @Test
    public void chainedAddition() {
        assertEquals("10", press("5+3+2=").getCurrentEntry());
    }

    @Test
    public void stepByStepNotPrecedence() {
        assertEquals("10", press("9-4*2=").getCurrentEntry());
    }

    @Test
    public void clearEntryKeepsOperator() {
        assertEquals("9", press("5+3c4=").getCurrentEntry());
    }

    @Test
    public void decimalsAddUp() {
        assertEquals("1", press("0.5+0.5=").getCurrentEntry());
    }

    @Test
    public void doubleOperatorSwaps() {
        assertEquals("15", press("5+*3=").getCurrentEntry());
    }

    @Test
    public void leadingZeroReplaced() {
        assertEquals("7", press("007").getCurrentEntry());
    }

    @Test
    public void negativeResult() {
        assertEquals("-2", press("3-5=").getCurrentEntry());
    }

    // ---------- Milestone 7: Error state ----------

    @Test
    public void divideByZeroShowsError() {
        assertEquals("Error", press("5/0=").getCurrentEntry());
    }

    @Test
    public void zeroDividedByZeroShowsError() {
        assertEquals("Error", press("0/0=").getCurrentEntry());
    }

    @Test
    public void errorIgnoresOperatorsAndEquals() {
        assertEquals("Error", press("5/0=+").getCurrentEntry());
        assertEquals("Error", press("5/0==").getCurrentEntry());
        assertEquals("Error", press("5/0=s").getCurrentEntry());
    }

    @Test
    public void digitAfterErrorStartsFresh() {
        // after Error, typing 2 + 3 = works like a brand-new calculation
        assertEquals("5", press("5/0=2+3=").getCurrentEntry());
    }

    @Test
    public void clearEntryAfterErrorResets() {
        assertEquals("0", press("5/0=c").getCurrentEntry());
    }

    @Test
    public void errorInTheMiddleOfAChain() {
        // 5 / 0 + : the + would calculate 5/0 -> Error
        assertEquals("Error", press("5/0+").getCurrentEntry());
    }

    // ---------- Milestone 7: 10-digit limit ----------

    @Test
    public void inputStopsAtTenDigits() {
        assertEquals("1234567890", press("123456789012").getCurrentEntry());
    }

    @Test
    public void minusAndDotDontCountAsDigits() {
        assertEquals("-0.123456789", press("0.123456789s").getCurrentEntry());
    }

    @Test
    public void noDotWhenDisplayFull() {
        assertEquals("1234567890", press("1234567890.").getCurrentEntry());
    }

    // ---------- Milestone 7: formatting results ----------

    @Test
    public void floatingPointNoiseHidden() {
        assertEquals("0.3", press("0.1+0.2=").getCurrentEntry());
    }

    @Test
    public void oneThirdRoundedToFit() {
        assertEquals("0.333333333", press("1/3=").getCurrentEntry());
    }

    @Test
    public void twoThirdsRoundsUp() {
        assertEquals("0.666666667", press("2/3=").getCurrentEntry());
    }

    @Test
    public void bigResultNoScientificNotation() {
        // 99999 * 99999 = 9999800001 (10 digits), not 9.999800001E9
        assertEquals("9999800001", press("99999*99999=").getCurrentEntry());
    }

    @Test
    public void tooBigShowsError() {
        // 99999 * 999999 = 99998900001 (11 digits): doesn't fit
        assertEquals("Error", press("99999*999999=").getCurrentEntry());
    }

    @Test
    public void tinyResultRoundsToZero() {
        // 0.000000001 / 10 is too small for 10 digits -> 0
        assertEquals("0", press("0.000000001/10=").getCurrentEntry());
    }

    @Test
    public void wholeNumberHasNoDecimalPoint() {
        assertEquals("100", press("50*2=").getCurrentEntry());
    }

    // ---------- Milestone 7: +/- ----------

    @Test
    public void toggleSignOnZeroDoesNothing() {
        assertEquals("0", press("s").getCurrentEntry());
    }

    @Test
    public void toggleSignOnZeroPointDoesNothing() {
        assertEquals("0.", press("0.s").getCurrentEntry());
    }

    @Test
    public void toggleSignTwiceGivesBackNumber() {
        assertEquals("7", press("7ss").getCurrentEntry());
    }

    @Test
    public void toggleSignOnResultIsUsedNext() {
        // 5 + 3 = 8, +/- -> -8, then + 2 = -6
        assertEquals("-6", press("5+3=s+2=").getCurrentEntry());
    }

    @Test
    public void toggleSignRightAfterOperator() {
        // 5 + +/- = means 5 + (-5) = 0
        assertEquals("0", press("5+s=").getCurrentEntry());
    }

    // ---------- Milestone 7: rotation (save / restore) ----------

    @Test
    public void stateSurvivesSaveAndRestore() {
        CalculatorEngine before = press("5+3");

        // what MainActivity saves in onSaveInstanceState...
        CalculatorEngine after = new CalculatorEngine();
        after.restoreState(before.getCurrentEntry(), before.getStoredValue(),
                before.getPendingOperator(), before.isStartNewEntry(), before.isError());

        // ...the calculation carries on as if nothing happened
        after.inputEquals();
        assertEquals("8", after.getCurrentEntry());
    }
}