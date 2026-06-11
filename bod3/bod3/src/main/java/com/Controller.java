package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class Controller {

    @FXML
    private Label lbl_result;
    @FXML
    private TextField txt_a;
    @FXML
    private TextField txt_b;

    @FXML
    void onCalculateClick(ActionEvent event) {
        try {
            double a = Double.parseDouble(txt_a.getText());
            double b = Double.parseDouble(txt_b.getText());

            if (a <= 0 || b <= 0) {
                lbl_result.setText("Алдаа");
                return;
            }

            double c = Math.sqrt(a * a + b * b);

            if (c == (long) c) {
                lbl_result.setText(String.valueOf((long) c));
            } else {
                lbl_result.setText(String.format("%.4f", c));
            }

        } catch (NumberFormatException e) {
            lbl_result.setText("Тоо оруулна уу");
        }
    }
}