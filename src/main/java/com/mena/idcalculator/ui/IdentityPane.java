package com.mena.idcalculator.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

/**
 * UI component for displaying the student identity card section.
 * Encapsulates all identity-related UI logic.
 */
public class IdentityPane extends VBox {

    private static final int IMAGE_SIZE = 100;
    private static final String NAME = "Mena Moheb Abdelshaheed";
    private static final String STUDENT_ID = "ID: 2300700";
    private static final String IMAGE_PATH = "/assets/images/profile.png";

    public IdentityPane() {
        super(8); // Spacing
        setupIdentitySection();
        applyStyles();
    }

    private void setupIdentitySection() {
        try {
            // Load and configure profile image
            Image image = new Image(getClass().getResourceAsStream(IMAGE_PATH));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(IMAGE_SIZE);
            imageView.setFitHeight(IMAGE_SIZE);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);

            // Create name label
            Label nameLabel = createStyledLabel(NAME, 16, true);

            // Create ID label
            Label idLabel = createStyledLabel(STUDENT_ID, 14, false);

            // Add all components
            this.getChildren().addAll(imageView, nameLabel, idLabel);

        } catch (Exception e) {
            // Fallback if image is not found
            System.err.println("Could not load profile image: " + e.getMessage());
            Label nameLabel = createStyledLabel(NAME, 16, true);
            Label idLabel = createStyledLabel(STUDENT_ID, 14, false);
            this.getChildren().addAll(nameLabel, idLabel);
        }
    }

    private Label createStyledLabel(String text, int fontSize, boolean bold) {
        Label label = new Label(text);
        String style = String.format(
                "-fx-font-size: %dpx; -fx-text-fill: white;%s",
                fontSize,
                bold ? " -fx-font-weight: bold;" : "");
        label.setStyle(style);
        return label;
    }

    private void applyStyles() {
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(15));
        this.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #667eea 0%, #764ba2 100%); " +
                        "-fx-background-radius: 0 0 10 10;");
    }
}
