package com.example.advancedcalc.gui;

import com.example.advancedcalc.bll.CalculatorLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;


public class HelloController {
   @FXML
    private TextField txtResult;
   private CalculatorLogic calculatorLogic = new CalculatorLogic();


    public void onClickBtnClear(ActionEvent actionEvent) {
        txtResult.setText("");
    }

    public void onClickBtnZeroPlusMinus(ActionEvent actionEvent) {
        txtResult.setText(-+Double.parseDouble(txtResult.getText()) + "");
    }

    public void onClickBtnPercent(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText().replaceAll("[+\\-*/%]$", "") + "%");
    }

    public void onClickBtnDivide(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText().replaceAll("[+\\-*/%]$", "") + "/");
    }

    public void onClickBtnSeven(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"7");
    }

    public void onClickBtnEight(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"8");
    }

    public void onClickBtnNine(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"9");
    }

    public void onClickBtnMultiply(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText().replaceAll("[+\\-*/%]$", "") + "*");
    }

    public void onClickBtnFour(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"4");
    }

    public void onClickBtnFive(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"5");
    }

    public void onClickBtnSix(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"6");
    }

    public void onClickBtnMinus(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText().replaceAll("[+\\-*/%]$", "") + "-");
    }

    public void onClickBtnOne(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"1");
    }

    public void onClickBtnTwo(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"2");
    }

    public void onClickBtnThree(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"3");
    }

    public void onClickBtnPlus(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText().replaceAll("[+\\-*/%]$", "") + "+");
    }

    public void onClickBtnZero(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+"0");
    }

    public void onClickBtnComma(ActionEvent actionEvent) {
        txtResult.setText(txtResult.getText()+".");
    }

    public void onClickBtnEquals(ActionEvent actionEvent) {
        String expression = txtResult.getText();
        String[] numbers;
        double result = 0;

        if (expression.contains("+")) {
            numbers = expression.split("\\+");
            result = calculatorLogic.add(Double.parseDouble(numbers[0]), Double.parseDouble(numbers[1]));
        } else if (expression.contains("-")) {
            numbers = expression.split("-");
            result = calculatorLogic.subtract(Double.parseDouble(numbers[0]), Double.parseDouble(numbers[1]));
        } else if (expression.contains("*")) {
            numbers = expression.split("\\*");
            result = calculatorLogic.multiply(Double.parseDouble(numbers[0]), Double.parseDouble(numbers[1]));
        } else if (expression.contains("/")) {
            numbers = expression.split("/");
            result = calculatorLogic.divide(Double.parseDouble(numbers[0]), Double.parseDouble(numbers[1]));
        } else if (expression.contains("%")) {
            numbers = expression.split("%");
            result = calculatorLogic.modulus(Double.parseDouble(numbers[0]), Double.parseDouble(numbers[1]));
        }


        txtResult.setText(result + "");

    }
}
