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
            errorLabel.setText("Үг оруулна уу!");
            return;
        }
        if (!input.matches("[a-zA-Z]+")) {
            errorLabel.setText("Зөвхөн латин үсэг оруулна уу!");
            return;
        }

        String result = Character.toUpperCase(input.charAt(0)) + input.substring(1);
        resultLabel.setText(result);
    }

    @FXML
    private void clear() {
        inputField.clear();
        resultLabel.setText("-");
        errorLabel.setText("");
    }
}