package com.mena.idcalculator.controller;

import com.mena.idcalculator.model.CalculatorModel;

/**
 * Controller class that handles all calculator operations and business logic.
 * Separates the logic from the UI layer.
 */
public class CalculatorController {

    private final CalculatorModel model;

    // Constants
    public static final int MAX_DISPLAY_LENGTH = 15;
    public static final String ERROR_MESSAGE = "Error";
    public static final String DIVIDE_BY_ZERO_MSG = "Cannot divide by zero";

    public CalculatorController(CalculatorModel model) {
        this.model = model;
    }

    public String processDigit(String currentDisplay, String digit) {
        if (model.isStartNewNumber() || currentDisplay.equals("0")) {
            model.setStartNewNumber(false);
            return digit;
        } else {
            if (currentDisplay.length() < MAX_DISPLAY_LENGTH) {
                return currentDisplay + digit;
            }
            return currentDisplay;
        }
    }

    public String processDecimal(String currentDisplay) {
        if (model.isStartNewNumber()) {
            model.setStartNewNumber(false);
            return "0.";
        } else if (!currentDisplay.contains(".")) {
            if (currentDisplay.length() < MAX_DISPLAY_LENGTH) {
                return currentDisplay + ".";
            }
        }
        return currentDisplay;
    }

    public String processOperator(String currentDisplay, String newOperator) {
        try {
            // Prevent operator on empty or invalid input
            if (currentDisplay.isEmpty() || currentDisplay.equals(".")) {
                return currentDisplay;
            }

            double currentNumber = Double.parseDouble(currentDisplay);

            // If we have a pending operation, calculate it first
            if (!model.getOperator().isEmpty() && !model.isStartNewNumber()) {
                double result = calculate(model.getFirstNumber(), currentNumber, model.getOperator());
                model.setFirstNumber(result);
                model.setOperator(newOperator);
                model.setStartNewNumber(true);
                return formatResult(result);
            } else {
                model.setFirstNumber(currentNumber);
                model.setOperator(newOperator);
                model.setStartNewNumber(true);
                return currentDisplay;
            }

        } catch (NumberFormatException e) {
            model.setErrorState(true);
            return ERROR_MESSAGE;
        } catch (ArithmeticException e) {
            model.setErrorState(true);
            return DIVIDE_BY_ZERO_MSG;
        }
    }

    public String processEquals(String currentDisplay) {
        if (model.getOperator().isEmpty()) {
            return currentDisplay;
        }

        try {
            if (currentDisplay.isEmpty() || currentDisplay.equals(".")) {
                return currentDisplay;
            }

            double secondNumber = Double.parseDouble(currentDisplay);
            double result = calculate(model.getFirstNumber(), secondNumber, model.getOperator());

            model.setOperator("");
            model.setStartNewNumber(true);
            return formatResult(result);

        } catch (NumberFormatException e) {
            model.setErrorState(true);
            return ERROR_MESSAGE;
        } catch (ArithmeticException e) {
            model.setErrorState(true);
            return DIVIDE_BY_ZERO_MSG;
        }
    }

    public String processBackspace(String currentDisplay) {
        if (currentDisplay.isEmpty() || model.isStartNewNumber()) {
            return currentDisplay;
        }

        if (currentDisplay.length() > 1) {
            return currentDisplay.substring(0, currentDisplay.length() - 1);
        } else {
            model.setStartNewNumber(true);
            return "0";
        }
    }

    public String processClear() {
        model.reset();
        return "0";
    }

    private double calculate(double a, double b, String op) {
        return switch (op) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> {
                if (b == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                yield a / b;
            }
            default -> 0;
        };
    }

    private String formatResult(double result) {
        // Check if result is effectively an integer
        if (result == (long) result) {
            return String.format("%d", (long) result);
        } else {
            // Format with up to 10 decimal places, removing trailing zeros
            String formatted = String.format("%.10f", result)
                    .replaceAll("0*$", "")
                    .replaceAll("\\.$", "");

            // Truncate if too long
            if (formatted.length() > MAX_DISPLAY_LENGTH) {
                return String.format("%.6e", result);
            }
            return formatted;
        }
    }

    public boolean shouldClearError() {
        return model.isErrorState();
    }

    public CalculatorModel getModel() {
        return model;
    }
}
