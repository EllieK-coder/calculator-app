package com.example.calculator;

@SuppressWarnings("unused")
public class CalculatorEngine {
    private String currentEntry = "0";
    private double storedValue = 0;
    private char pendingOperator = ' ';   // ' ' means none
    private boolean startNewEntry = false;

    public String getCurrentEntry() {
        return currentEntry;
    }

    // Digit key: only changes currentEntry
    public void inputDigit(char d) {
        String digit = String.valueOf(d);

        if (startNewEntry) {
            // just pressed an operator: start a fresh number
            currentEntry = digit;
            startNewEntry = false;
        } else if ("0".equals(currentEntry)) {
            // replace the leading zero: "0" + 5 -> "5", not "05"
            currentEntry = digit;
        } else {
            // append: "12" + 3 -> "123"
            currentEntry = currentEntry + digit;
        }
    }

    // Decimal point (.)
    public void inputDecimal() {
        if (startNewEntry) {
            currentEntry = "0.";
            startNewEntry = false;
        } else if (!currentEntry.contains(".")) {
            currentEntry = currentEntry + ".";
        }
    }

    // Operator (+, -, *, /)
    public void inputOperator(char op) {
        double current = parseCurrent();

        if (pendingOperator != ' ' && !startNewEntry) {
            storedValue = calculate(storedValue, pendingOperator, current);
            currentEntry = formatResult(storedValue);
        } else {
            storedValue = current;
        }

        pendingOperator = op;
        startNewEntry = true;
    }

    // Equals (=)
    public void inputEquals() {
        if (pendingOperator != ' ') {
            double current = parseCurrent();
            storedValue = calculate(storedValue, pendingOperator, current);
            currentEntry = formatResult(storedValue);
            pendingOperator = ' ';
            startNewEntry = true;
        }
    }

    // Clear (C)
    public void clear() {
        currentEntry = "0";
        storedValue = 0;
        pendingOperator = ' ';
        startNewEntry = false;
    }

    // Clear Entry (CE)
    public void clearEntry() {
        currentEntry = "0";
    }

    // Toggle Sign (+/-)
    public void toggleSign() {
        if ("0".equals(currentEntry)) {
            return;
        }
        if (currentEntry.startsWith("-")) {
            currentEntry = currentEntry.substring(1);
        } else {
            currentEntry = "-" + currentEntry;
        }
    }

    private double calculate(double a, char op, double b) {
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            case '/': return a / b;
            default:  return b;
        }
    }

    private double parseCurrent() {
        try {
            return Double.parseDouble(currentEntry);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String formatResult(double val) {
        if (Double.isNaN(val) || Double.isInfinite(val)) {
            return "Error";
        }
        if (val == (long) val) {
            return String.valueOf((long) val);
        }
        return String.valueOf(val);
    }
}
