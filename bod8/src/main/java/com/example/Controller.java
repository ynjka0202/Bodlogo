package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML private TextField inputField;
    @FXML private Label resultLabel;
    @FXML private Label errorLabel;

    @FXML
    private void calculate() {
        errorLabel.setText("");
        resultLabel.setText("-");

        String input = inputField.getText().trim();

        if (input.isEmpty()) {
            errorLabel.setText("Тоо оруулна уу!");
            return;
        }
        if (!input.matches("[1-9][0-9]*")) {
            errorLabel.setText("Зөвхөн натурал тоо оруулна уу!");
            return;
        }
        if (input.length() > 50) {
            errorLabel.setText("Оронгийн тоо 50-аас ихгүй байх ёстой!");
            return;
        }

        String current = input;
        while (current.length() > 1 || Integer.parseInt(current) > 9) {
            int sum = 0;
            for (char c : current.toCharArray()) {
                sum += c - '0';
            }
            current = String.valueOf(sum);
        }

        resultLabel.setText(current);
    }

    @FXML
    private void clear() {
        inputField.clear();
        resultLabel.setText("-");
        errorLabel.setText("");
    }
}