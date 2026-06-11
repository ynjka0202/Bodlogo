package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML private TextField s1Field;
    @FXML private TextField s2Field;
    @FXML private TextField s3Field;
    @FXML private TextField s4Field;
    @FXML private Label resultLabel;
    @FXML private Label errorLabel;

    @FXML
    private void calculate() {
        errorLabel.setText("");
        resultLabel.setText("-");
        resultLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #7b1fa2;");

        String[] inputs = {
            s1Field.getText().trim(),
            s2Field.getText().trim(),
            s3Field.getText().trim(),
            s4Field.getText().trim()
        };

        int[] s = new int[4];
        for (int i = 0; i < 4; i++) {
            if (inputs[i].isEmpty()) {
                errorLabel.setText("Бүх 4 савааны уртыг оруулна уу!");
                return;
            }
            try {
                s[i] = Integer.parseInt(inputs[i]);
            } catch (NumberFormatException e) {
                errorLabel.setText("Зөвхөн бүхэл тоо оруулна уу!");
                return;
            }
            if (s[i] <= 0 || s[i] > 100) {
                errorLabel.setText("Савааны урт 1-100 хооронд байх ёстой!");
                return;
            }
        }

        boolean hasTriangle = false;
        boolean hasSegment = false;

        for (int skip = 0; skip < 4; skip++) {
            int[] tri = new int[3];
            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (i != skip) tri[idx++] = s[i];
            }

            int a = tri[0], b = tri[1], c = tri[2];

            if (a + b > c && a + c > b && b + c > a) {
                hasTriangle = true;
            } else if (a + b == c || a + c == b || b + c == a) {
                hasSegment = true;
            }
        }

        if (hasTriangle) {
            resultLabel.setText("TRIANGLE");
            resultLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #1a7a3c;");
        } else if (hasSegment) {
            resultLabel.setText("SEGMENT");
            resultLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #b85c00;");
        } else {
            resultLabel.setText("IMPOSSIBLE");
            resultLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #cc2222;");
        }
    }

    @FXML
    private void clear() {
        s1Field.clear();
        s2Field.clear();
        s3Field.clear();
        s4Field.clear();
        resultLabel.setText("-");
        resultLabel.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #7b1fa2;");
        errorLabel.setText("");
    }
}