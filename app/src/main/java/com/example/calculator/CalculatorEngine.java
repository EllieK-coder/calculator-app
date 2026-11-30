package com.example.calculator;

import java.math.BigDecimal;
import java.math.RoundingMode;

// The calculator's "brain". Plain Java, no Android code, so JUnit can test it.
//
// State:
//   currentEntry    - the number on the display, as text ("12.5")
//   storedValue     - the number remembered before the operator
//   pendingOperator - '+', '-', '*', '/' or ' ' (none)
//   startNewEntry   - true when the next digit should start a NEW number
//   error           - true after a divide by zero or a result too big to show
public class CalculatorEngine {

    // The display has room for 10 digits (the brief asks for at least 10).
    public static final int MAX_DIGITS = 10;
    public static final String ERROR = "Error";

    // Results must stay below 10^10, i.e. at most 10 digits before the point.
    private static final BigDecimal LIMIT = BigDecimal.TEN.pow(MAX_DIGITS);

    private String currentEntry = "0";
    private double storedValue = 0;
    private char pendingOperator = ' ';   // ' ' means none
    private boolean startNewEntry = false;
    private boolean error = false;

    // ---------- Reading the state ----------

    public String getCurrentEntry() {
        return error ? ERROR : currentEntry;
    }

    public double getStoredValue() {
        return storedValue;
    }

    public char getPendingOperator() {
        return pendingOperator;
    }

    public boolean isStartNewEntry() {
        return startNewEntry;
    }

    public boolean isError() {
        return error;
    }

    // Used by MainActivity to put the state back after a screen rotation.
    public void restoreState(String entry, double stored, char operator,
                             boolean startNew, boolean isError) {
        currentEntry = entry;
        storedValue = stored;
        pendingOperator = operator;
        startNewEntry = startNew;
        error = isError;
    }

    // ---------- Keys ----------

    // Digit key: only changes currentEntry
    public void inputDigit(char d) {
        if (error) {
            clear();                       // after Error, typing starts over
        }
        String digit = String.valueOf(d);

        if (startNewEntry) {
            // just pressed an operator or =: start a fresh number
            currentEntry = digit;
            startNewEntry = false;
        } else if ("0".equals(currentEntry)) {
            // replace the leading zero: "0" + 5 -> "5", not "05"
            currentEntry = digit;
        } else if (countDigits(currentEntry) < MAX_DIGITS) {
            // append: "12" + 3 -> "123", but only while there is room
            currentEntry = currentEntry + digit;
        }
        // else: display full, ignore the key
    }

    // Decimal point (.)
    public void inputDecimal() {
        if (error) {
            clear();
        }
        if (startNewEntry) {
            currentEntry = "0.";
            startNewEntry = false;
        } else if (!currentEntry.contains(".")
                && countDigits(currentEntry) < MAX_DIGITS) {
            // only one dot, and only if a digit can still follow it
            currentEntry = currentEntry + ".";
        }
    }

    // Operator (+, -, *, /)
    public void inputOperator(char op) {
        if (error) {
            return;                        // only digits, . and C/CE get out of Error
        }
        double current = parseCurrent();

        if (pendingOperator != ' ' && !startNewEntry) {
            // something is pending and a new number was typed: calculate first
            if (!applyResult(calculate(storedValue, pendingOperator, current))) {
                return;                    // result was an error
            }
        } else {
            storedValue = current;
        }

        pendingOperator = op;
        startNewEntry = true;
    }

    // Equals (=)
    public void inputEquals() {
        if (error || pendingOperator == ' ') {
            return;
        }
        double current = parseCurrent();
        if (!applyResult(calculate(storedValue, pendingOperator, current))) {
            return;
        }
        pendingOperator = ' ';
        startNewEntry = true;
    }

    // Clear (C): reset everything
    public void clear() {
        currentEntry = "0";
        storedValue = 0;
        pendingOperator = ' ';
        startNewEntry = false;
        error = false;
    }

    // Clear Entry (CE): only the number being typed (or reset after Error)
    public void clearEntry() {
        if (error) {
            clear();
            return;
        }
        currentEntry = "0";
        startNewEntry = false;
    }

    // Toggle Sign (+/-): flips the number on the display
    public void toggleSign() {
        if (error || parseCurrent() == 0) {
            return;                        // nothing to flip: "0", "0.", "0.00"
        }
        if (currentEntry.startsWith("-")) {
            currentEntry = currentEntry.substring(1);
        } else {
            currentEntry = "-" + currentEntry;
        }
        // startNewEntry is left as it is:
        //  - after "=":       the flipped result can be used in the next calculation
        //  - after "5 +":     "5 + +/- =" means 5 + (-5) = 0
        //  - while typing:    you keep typing the same (now negative) number
    }

    // ---------- Helpers ----------

    private double calculate(double a, char op, double b) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
            default:  return b;
        }
    }

    // currentEntry is always a valid number now (Error is stored separately),
    // so no try/catch is needed. If this ever throws, it's a real bug.
    private double parseCurrent() {
        return Double.parseDouble(currentEntry);
    }

    // Formats a result and stores it. Returns false (and enters Error) if it can't be shown.
    private boolean applyResult(double value) {
        String text = formatResult(value);
        if (text == null) {
            error = true;
            pendingOperator = ' ';
            startNewEntry = true;
            return false;
        }
        currentEntry = text;
        storedValue = Double.parseDouble(text);   // keep the ROUNDED value, like a real calculator
        return true;
    }

    // Turns a double into display text with at most 10 digits.
    // Returns null if it can't be shown (divide by zero, or too big).
    String formatResult(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return null;                               // e.g. 5 / 0, 0 / 0
        }

        // BigDecimal.valueOf avoids binary noise better than new BigDecimal(double)
        BigDecimal bd = BigDecimal.valueOf(value);

        // How many digits are before the decimal point? (123.45 -> 3, 0.5 -> 1)
        int intDigits = bd.abs().setScale(0, RoundingMode.DOWN).toPlainString().length();
        if (intDigits > MAX_DIGITS) {
            return null;                               // too big for the display
        }

        // Use the remaining positions for decimals, rounding the rest away.
        // This is what hides 0.30000000000000004 -> 0.3
        bd = bd.setScale(MAX_DIGITS - intDigits, RoundingMode.HALF_UP);

        // Rounding up can add a digit: 9999999999.6 -> 10000000000
        if (bd.abs().compareTo(LIMIT) >= 0) {
            return null;
        }

        // 5.000 -> 5, and toPlainString never uses scientific notation (no 1E+10)
        bd = bd.stripTrailingZeros();
        if (bd.signum() == 0) {
            return "0";                                // avoid "0E-9" style zeros
        }
        return bd.toPlainString();
    }

    // Counts only the digits: "-12.5" -> 3
    private int countDigits(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                count++;
            }
        }
        return count;
    }
}