package com.mena.idcalculator;

import com.mena.idcalculator.controller.CalculatorController;
import com.mena.idcalculator.model.CalculatorModel;
import com.mena.idcalculator.ui.CalculatorPane;
import com.mena.idcalculator.ui.IdentityPane;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Main application class for JavaFX Personal Identity Calculator.
 * Entry point that assembles all components following MVC pattern.
 * 
 * @author Mena Moheb Abdelshaheed
 * @studentID 2300700
 * @version 1.0
 */
public class MainApp extends Application {

    private static final String WINDOW_TITLE = "JavaFX Personal Identity Calculator";
    private static final int WINDOW_WIDTH = 320;
    private static final int WINDOW_HEIGHT = 480;

    @Override
    public void start(Stage stage) {

        // Initialize MVC components
        CalculatorModel model = new CalculatorModel();
        CalculatorController controller = new CalculatorController(model);

        // Create UI components
        IdentityPane identityPane = new IdentityPane();
        CalculatorPane calculatorPane = new CalculatorPane(controller);

        // Assemble main layout
        BorderPane root = new BorderPane();
        root.setTop(identityPane);
        root.setCenter(calculatorPane);
        root.setStyle("-fx-background-color: #e0e0e0;");

        // Create scene
        Scene scene = new Scene(root, WINDOW_WIDTH, WINDOW_HEIGHT);

        // Add keyboard support
        scene.addEventFilter(KeyEvent.KEY_TYPED, event -> {
            calculatorPane.handleKeyInput(event.getCharacter());
            event.consume();
        });

        // Configure stage
        setApplicationIcon(stage);
        stage.setTitle(WINDOW_TITLE);
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        // Request focus for keyboard input
        calculatorPane.getDisplay().requestFocus();
    }

    private void setApplicationIcon(Stage stage) {
        try {
            Image icon = new Image(getClass().getResourceAsStream("/assets/images/profile.png"));
            stage.getIcons().add(icon);
        } catch (Exception e) {
            System.err.println("Could not load application icon: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
