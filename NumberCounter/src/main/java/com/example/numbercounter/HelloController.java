package com.example.numbercounter; // Make sure this matches your project's package name

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {


    @FXML
    private TextField countLabel;
    @FXML
    private Button increaseButton;
    @FXML
    private Button decreaseButton;


    private int count = 0;

    @FXML
    public void initialize() {

        countLabel.setId("countLabel");
        increaseButton.setId("increaseButton");
        decreaseButton.setId("decreaseButton");


        updateLabel();
    }

    @FXML
    public void onIncreaseClick() {
        count++;
        updateLabel();
    }

    @FXML
    public void onDecreaseClick() {
        count--;
        updateLabel();
    }


    public void updateLabel() {
        countLabel.setText(String.valueOf(count));
    }
}