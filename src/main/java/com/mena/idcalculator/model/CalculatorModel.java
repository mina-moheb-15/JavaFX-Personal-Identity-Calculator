package com.mena.idcalculator.model;

/**
 * Model class that maintains the state of the calculator.
 * Follows the Model-View-Controller pattern.
 */
public class CalculatorModel {
    private double firstNumber;
    private String operator;
    private boolean startNewNumber;
    private boolean errorState;

    public CalculatorModel() {
        reset();
    }

    public double getFirstNumber() {
        return firstNumber;
    }

    public void setFirstNumber(double firstNumber) {
        this.firstNumber = firstNumber;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public boolean isStartNewNumber() {
        return startNewNumber;
    }

    public void setStartNewNumber(boolean startNewNumber) {
        this.startNewNumber = startNewNumber;
    }

    public boolean isErrorState() {
        return errorState;
    }

    public void setErrorState(boolean errorState) {
        this.errorState = errorState;
    }

    /**
     * Resets all calculator state to initial values
     */
    public void reset() {
        this.firstNumber = 0;
        this.operator = "";
        this.startNewNumber = true;
        this.errorState = false;
    }
}
