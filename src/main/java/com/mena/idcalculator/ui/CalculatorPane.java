package com.mena.idcalculator.ui;

import com.mena.idcalculator.controller.CalculatorController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

/**
 * UI component for the calculator display and button grid.
 * Handles all calculator UI elements and user interactions.
 */
public class CalculatorPane extends VBox {

    private static final int BUTTON_SIZE = 60;
    private static final int DISPLAY_HEIGHT = 50;

    private final TextField display;
    private final CalculatorController controller;

    public CalculatorPane(CalculatorController controller) {
        super(10); // Spacing
        this.controller = controller;
        this.display = new TextField();

        setupDisplay();
        GridPane buttonGrid = createButtonGrid();

        this.getChildren().addAll(display, buttonGrid);
        this.setPadding(new Insets(10));
        this.setAlignment(Pos.CENTER);
    }

    private void setupDisplay() {
        display.setEditable(false);
        display.setPrefHeight(DISPLAY_HEIGHT);
        display.setAlignment(Pos.CENTER_RIGHT);
        display.setText("0");
        display.setStyle(
                "-fx-font-size: 20px; " +
                        "-fx-font-weight: bold; " +
                        "-fx-background-color: #f0f0f0; " +
                        "-fx-border-color: #ccc; " +
                        "-fx-border-width: 1px; " +
                        "-fx-padding: 5px;");
    }

    private GridPane createButtonGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);
        grid.setAlignment(Pos.CENTER);

        String[][] buttonLayout = {
                { "7", "8", "9", "/" },
                { "4", "5", "6", "*" },
                { "1", "2", "3", "-" },
                { "0", ".", "=", "+" },
                { "C", "⌫", "", "" }
        };

        for (int row = 0; row < buttonLayout.length; row++) {
            for (int col = 0; col < buttonLayout[row].length; col++) {
                String btnText = buttonLayout[row][col];
                if (btnText.isEmpty())
                    continue;

                Button btn = createStyledButton(btnText);
                grid.add(btn, col, row);
            }
        }

        return grid;
    }

    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setPrefSize(BUTTON_SIZE, BUTTON_SIZE);
        btn.setOnAction(e -> handleButton(text));

        // Apply styling based on button type
        applyButtonStyle(btn, text);

        // Add hover effect
        btn.setOnMouseEntered(e -> btn.setOpacity(0.8));
        btn.setOnMouseExited(e -> btn.setOpacity(1.0));

        return btn;
    }

    private void applyButtonStyle(Button btn, String text) {
        if (text.matches("[0-9]") || text.equals(".")) {
            btn.setStyle(
                    "-fx-font-size: 16px; " +
                            "-fx-background-color: #ffffff; " +
                            "-fx-border-color: #ccc; " +
                            "-fx-border-width: 1px;");
        } else if (text.matches("[+\\-*/]")) {
            btn.setStyle(
                    "-fx-font-size: 16px; " +
                            "-fx-background-color: #ff9500; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-weight: bold;");
        } else if (text.equals("=")) {
            btn.setStyle(
                    "-fx-font-size: 16px; " +
                            "-fx-background-color: #4CAF50; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-weight: bold;");
        } else {
            btn.setStyle(
                    "-fx-font-size: 16px; " +
                            "-fx-background-color: #f44336; " +
                            "-fx-text-fill: white; " +
                            "-fx-font-weight: bold;");
        }
    }

    private void handleButton(String text) {
        // Clear error state when user interacts
        if (controller.shouldClearError() && !text.equals("C")) {
            display.setText(controller.processClear());
        }

        String result = null;

        if (text.matches("[0-9]")) {
            result = controller.processDigit(display.getText(), text);
        } else if (text.equals(".")) {
            result = controller.processDecimal(display.getText());
        } else if (text.matches("[+\\-*/]")) {
            result = controller.processOperator(display.getText(), text);
        } else if (text.equals("=")) {
            result = controller.processEquals(display.getText());
        } else if (text.equals("C")) {
            result = controller.processClear();
        } else if (text.equals("⌫")) {
            result = controller.processBackspace(display.getText());
        }

        if (result != null) {
            display.setText(result);
        }
    }

    public void handleKeyInput(String character) {
        if (character.matches("[0-9]")) {
            handleButton(character);
        } else if (character.equals(".")) {
            handleButton(".");
        } else if (character.matches("[+\\-*/]")) {
            handleButton(character);
        } else if (character.equals("\r") || character.equals("\n")) {
            handleButton("=");
        } else if (character.equals("c") || character.equals("C")) {
            handleButton("C");
        }
    }

    public TextField getDisplay() {
        return display;
    }
}
