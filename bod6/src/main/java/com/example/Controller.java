package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML private TextField aField;
    @FXML private TextField bField;
    @FXML private Label resultLabel;
    @FXML private Label errorLabel;

    @FXML
    private void calculate() {
        errorLabel.setText("");
        resultLabel.setText("-");

        String aStr = aField.getText().trim();
        String bStr = bField.getText().trim();

        if (aStr.isEmpty() || bStr.isEmpty()) {
            errorLabel.setText("a болон b утгуудыг оруулна уу!");
            return;
        }

        int a, b;
        try {
            a = Integer.parseInt(aStr);
            b = Integer.parseInt(bStr);
        } catch (NumberFormatException e) {
            errorLabel.setText("Зөвхөн бүхэл тоо оруулна уу!");
            return;
        }

        if (a < 0 || a > 16) {
            errorLabel.setText("a нь 0-16 хооронд байх ёстой!");
            return;
        }
        if (b < 0 || b > 99) {
            errorLabel.setText("b нь 0-99 хооронд байх ёстой!");
            return;
        }

        // N % 17 == a, N % 100 == b
        // N % 1700 = ?
        // 1700 = 17 * 100
        // Хятадын үлдэгдлийн теорем (CRT) ашиглана
        // N = 100*k + b гэж тавиад 17-д хуваахад:
        // (100*k + b) % 17 == a
        // 100 % 17 == 15, тиймээс: 15*k % 17 == (a - b%17 + 17) % 17
        // 15-ийн урвуу элемент mod 17: 15*8 = 120 = 7*17+1, тиймээс 15^-1 = 8
        // k = 8 * (a - b%17 + 17) % 17

        int bMod17 = b % 17;
        int diff = ((a - bMod17) % 17 + 17) % 17;
        int k = (8 * diff) % 17;

        int result = 100 * k + b;

        resultLabel.setText(String.valueOf(result));
    }

    @FXML
    private void clear() {
        aField.clear();
        bField.clear();
        resultLabel.setText("-");
        errorLabel.setText("");
    }
}