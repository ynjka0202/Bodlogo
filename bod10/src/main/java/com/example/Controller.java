package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Controller {

    @FXML private TextField dField, mField, yField;
    @FXML private TextField d1Field, m1Field, y1Field;

    @FXML private Label resultLabel;
    @FXML private Label infoLabel;
    @FXML private Label ruleLabel;
    @FXML private Label errorLabel;

    @FXML
    private void calculate() {
        errorLabel.setText("");
        infoLabel.setText("");
        ruleLabel.setText("");

        int d, m, y, d1, m1, y1;
        try {
            d  = Integer.parseInt(dField.getText().trim());
            m  = Integer.parseInt(mField.getText().trim());
            y  = Integer.parseInt(yField.getText().trim());
            d1 = Integer.parseInt(d1Field.getText().trim());
            m1 = Integer.parseInt(m1Field.getText().trim());
            y1 = Integer.parseInt(y1Field.getText().trim());
        } catch (NumberFormatException e) {
            errorLabel.setText("Бүх талбарыг зөв бүхэл тоогоор бөглөнө үү!");
            resultLabel.setText("?");
            return;
        }

        LocalDate actual, due;
        try {
            actual = LocalDate.of(y, m, d);
            due    = LocalDate.of(y1, m1, d1);
        } catch (Exception e) {
            errorLabel.setText("Огноо буруу байна! (жишээ: 31/02 байхгүй)");
            resultLabel.setText("?");
            return;
        }

        long fine;
        String info, rule;

        if (!actual.isAfter(due)) {
         
            fine = 0;
            info = "Хугацаандаа тушаасан";
            rule = "Торгууль байхгүй";
        } else if (actual.getYear() != due.getYear()) {
            // Өөр жил → 10,000₮
            fine = 10000;
            info = "Өөр жилд тушаасан (" + due.getYear() + " → " + actual.getYear() + ")";
            rule = "Дүрэм: жилийн хязгаар давсан → 10,000₮";
        } else if (actual.getMonthValue() != due.getMonthValue()) {
            // Нэг жилд, өөр сар → хоцорсон сар * 500₮
            long months = ChronoUnit.MONTHS.between(
                due.withDayOfMonth(1),
                actual.withDayOfMonth(1)
            );
            fine = months * 500;
            info = months + " сар хоцорсон";
            rule = "Дүрэм: нэг жилд, өөр сар → сар бүр 500₮";
        } else {
            // Нэг сард → хоцорсон хоног * 15₮
            long days = ChronoUnit.DAYS.between(due, actual);
            fine = days * 15;
            info = days + " хоног хоцорсон";
            rule = "Дүрэм: нэг сард → хоног бүр 15₮";
        }

        resultLabel.setText(String.valueOf(fine));
        infoLabel.setText(info);
        ruleLabel.setText(rule);
    }

    @FXML
    private void clear() {
        dField.clear(); mField.clear(); yField.clear();
        d1Field.clear(); m1Field.clear(); y1Field.clear();
        resultLabel.setText("?");
        infoLabel.setText("");
        ruleLabel.setText("");
        errorLabel.setText("");
    }
}