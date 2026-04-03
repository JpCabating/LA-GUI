package com.example.charactercounter;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class HelloController {

    @FXML
    private TextArea messageTextArea;

    @FXML
    private TextField characterTextField;

    @FXML
    private Button countButton;

    @FXML
    private Label countLabel;

    @FXML
    public void initialize() {

        messageTextArea.setId("messageTextArea");
        characterTextField.setId("characterTextField");
        countButton.setId("countButton");
        countLabel.setId("countLabel");
    }

    @FXML
    protected void onCountButtonClick() {
        String text = messageTextArea.getText();
        String charInput = characterTextField.getText();


        if (charInput == null || charInput.length() != 1) {
            countLabel.setText("0");
            return;
        }

        char targetChar = charInput.charAt(0);
        int count = 0;

        for (char c : text.toCharArray()) {
            if (c == targetChar) {
                count++;
            }
        }

        countLabel.setText(String.valueOf(count));
    }
}