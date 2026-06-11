package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class Controller {

    @FXML private RadioButton manualMode;
    @FXML private RadioButton sliderMode;
    @FXML private VBox manualPane;
    @FXML private VBox sliderPane;

    @FXML private TextField n1Field;
    @FXML private TextField n2Field;
    @FXML private TextField n3Field;

    @FXML private Slider slider1;
    @FXML private Slider slider2;
    @FXML private Slider slider3;
    @FXML private Label sliderVal1;
    @FXML private Label sliderVal2;
    @FXML private Label sliderVal3;

    @FXML private Label resultLabel;
    @FXML private Label compare1;
    @FXML private Label compare2;
    @FXML private Label compare3;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        slider1.valueProperty().addListener((obs, oldVal, newVal) -> updateSliderLabels());
        slider2.valueProperty().addListener((obs, oldVal, newVal) -> updateSliderLabels());
        slider3.valueProperty().addListener((obs, oldVal, newVal) -> updateSliderLabels());
    }

    private void updateSliderLabels() {
        sliderVal1.setText(String.valueOf((int) slider1.getValue()));
        sliderVal2.setText(String.valueOf((int) slider2.getValue()));
        sliderVal3.setText(String.valueOf((int) slider3.getValue()));
    }

    @FXML
    private void onModeChange() {
        boolean isSlider = sliderMode.isSelected();
        manualPane.setVisible(!isSlider);
        manualPane.setManaged(!isSlider);
        sliderPane.setVisible(isSlider);
        sliderPane.setManaged(isSlider);
        resultLabel.setText("?");
        compare1.setText("");
        compare2.setText("");
        compare3.setText("");
        errorLabel.setText("");
    }

    @FXML
    private void calculate() {
        errorLabel.setText("");
        int a, b, c;

        if (sliderMode.isSelected()) {
            a = (int) slider1.getValue();
            b = (int) slider2.getValue();
            c = (int) slider3.getValue();
        } else {
            try {
                a = Integer.parseInt(n1Field.getText().trim());
                b = Integer.parseInt(n2Field.getText().trim());
                c = Integer.parseInt(n3Field.getText().trim());
            } catch (NumberFormatException e) {
                errorLabel.setText("Гурван бүхэл тоо оруулна уу!");
                return;
            }
        }

        int max = Math.max(a, Math.max(b, c));
        resultLabel.setText(String.valueOf(max));

        compare1.setText((a == max ? "★ " : "   ") + "1-р тоо: " + a);
        compare2.setText((b == max ? "★ " : "   ") + "2-р тоо: " + b);
        compare3.setText((c == max ? "★ " : "   ") + "3-р тоо: " + c);
    }

    @FXML
    private void clear() {
        n1Field.clear();
        n2Field.clear();
        n3Field.clear();
        slider1.setValue(0);
        slider2.setValue(0);
        slider3.setValue(0);
        sliderVal1.setText("0");
        sliderVal2.setText("0");
        sliderVal3.setText("0");
        resultLabel.setText("?");
        compare1.setText("");
        compare2.setText("");
        compare3.setText("");
        errorLabel.setText("");
    }
}