package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.math.BigInteger;

public class Controller {

    @FXML private TextField inputField;
    @FXML private Label countLabel;
    @FXML private Label maxPalinLabel;
    @FXML private Label errorLabel;

    @FXML
    private void calculate() {
        errorLabel.setText("");
        countLabel.setText("-");
        maxPalinLabel.setText("-");

        String input = inputField.getText().trim();

        if (input.isEmpty()) {
            errorLabel.setText("Тоо оруулна уу!");
            return;
        }
        if (!input.matches("[1-9][0-9]*")) {
            errorLabel.setText("Зөвхөн натурал тоо оруулна уу! Тэг цифр агуулаагүй байх ёстой.");
            return;
        }
        if (input.contains("0")) {
            errorLabel.setText("Тоо тэг цифр агуулж болохгүй!");
            return;
        }
        if (input.length() % 2 != 0) {
            errorLabel.setText("Цифрүүд тэгш тооны байх ёстой!");
            return;
        }

        int[] freq = new int[10];
        for (char c : input.toCharArray()) {
            freq[c - '0']++;
        }

        int half = input.length() / 2;

        int[] halfFreq = new int[10];
        for (int i = 1; i <= 9; i++) {
            halfFreq[i] = freq[i] / 2;
        }

        BigInteger totalCount = factorial(half);
        for (int i = 1; i <= 9; i++) {
            totalCount = totalCount.divide(factorial(halfFreq[i]));
        }

        StringBuilder leftHalf = new StringBuilder();
        for (int d = 9; d >= 1; d--) {
            for (int j = 0; j < halfFreq[d]; j++) {
                leftHalf.append(d);
            }
        }
        String rightHalf = new StringBuilder(leftHalf.toString()).reverse().toString();
        String maxPalindrome = leftHalf.toString() + rightHalf;

        countLabel.setText(totalCount.toString());
        maxPalinLabel.setText(maxPalindrome);
    }

    private BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    @FXML
    private void clear() {
        inputField.clear();
        countLabel.setText("-");
        maxPalinLabel.setText("-");
        errorLabel.setText("");
    }
}