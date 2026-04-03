package com.example.surveyprogressindicator;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;

public class HelloController {

    // These match your Scene Builder fx:id names
    @FXML private ProgressBar progressBar;
    @FXML private TextField nameField;
    @FXML private TextField birthField;
    @FXML private TextField genderField;
    @FXML private TextField numberField;
    @FXML private TextField emailField;
    @FXML private Button submitButton;
    @FXML private Label messageLabel;

    @FXML
    public void initialize() {

        progressBar.setId("progressBar");
        nameField.setId("nameField");
        birthField.setId("birthField");
        genderField.setId("genderField");
        numberField.setId("numberField");
        emailField.setId("emailField");
        submitButton.setId("submitButton");
        messageLabel.setId("messageLabel");


        nameField.textProperty().addListener((o, oldV, newV) -> checkProgress());
        birthField.textProperty().addListener((o, oldV, newV) -> checkProgress());
        genderField.textProperty().addListener((o, oldV, newV) -> checkProgress());
        numberField.textProperty().addListener((o, oldV, newV) -> checkProgress());
        emailField.textProperty().addListener((o, oldV, newV) -> checkProgress());
    }


    public void checkProgress() {
        double count = 0;

        if (!nameField.getText().isEmpty()) { count++; }
        if (!birthField.getText().isEmpty()) { count++; }
        if (!genderField.getText().isEmpty()) { count++; }
        if (!numberField.getText().isEmpty()) { count++; }
        if (!emailField.getText().isEmpty()) { count++; }


        progressBar.setProgress(count / 5.0);
    }

    @FXML
    protected void onSubmitClick() {
        // Checking if everything is filled
        if (nameField.getText().isEmpty() || birthField.getText().isEmpty() ||
                genderField.getText().isEmpty() || numberField.getText().isEmpty() ||
                emailField.getText().isEmpty()) {

            messageLabel.setText("All fields are required");
        } else {
            messageLabel.setText("Thank you for answering");
        }
    }
}