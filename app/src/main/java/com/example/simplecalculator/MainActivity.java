package com.example.simplecalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvDisplay;
    private String currentInput = "";
    private String firstOperand = "";
    private String operator = "";
    private boolean newOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] digitIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        for (int id : digitIds) {
            findViewById(id).setOnClickListener(this::onDigitClick);
        }

        findViewById(R.id.btnDot).setOnClickListener(this::onDotClick);

        findViewById(R.id.btnAdd).setOnClickListener(v -> onOperatorClick("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> onOperatorClick("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> onOperatorClick("×"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> onOperatorClick("÷"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> onEqualClick());

        findViewById(R.id.btnC).setOnClickListener(v -> onClearClick());
    }

    private void onDigitClick(View v) {
        Button btn = (Button) v;
        String digit = btn.getText().toString();

        if (newOperation) {
            currentInput = "";
            newOperation = false;
        }

        if (currentInput.equals("0") && !digit.equals(".")) {
            currentInput = digit;
        } else {
            currentInput += digit;
        }

        updateDisplay();
    }

    private void onDotClick(View v) {
        if (newOperation) {
            currentInput = "0";
            newOperation = false;
        }

        if (!currentInput.contains(".")) {
            if (currentInput.isEmpty()) {
                currentInput = "0.";
            } else {
                currentInput += ".";
            }
        }

        updateDisplay();
    }

    private void onOperatorClick(String op) {
        if (!currentInput.isEmpty()) {
            if (!firstOperand.isEmpty() && !operator.isEmpty()) {
                calculate();
            } else {
                firstOperand = currentInput;
            }
        } else if (!firstOperand.isEmpty()) {
            // можно менять операцию
        } else {
            firstOperand = "0";
        }

        operator = op;
        newOperation = true;
        updateDisplay();
    }

    private void onEqualClick() {
        if (!currentInput.isEmpty() && !firstOperand.isEmpty() && !operator.isEmpty()) {
            calculate();
            newOperation = true;
        }
    }

    private void calculate() {
        double num1 = Double.parseDouble(firstOperand);
        double num2 = Double.parseDouble(currentInput);
        double result = 0;

        switch (operator) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "×": result = num1 * num2; break;
            case "÷":
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    tvDisplay.setText("Ошибка");
                    clearAll();
                    return;
                }
                break;
        }

        String resultStr = (result == (long) result) ? String.valueOf((long) result) : String.valueOf(result);
        tvDisplay.setText(resultStr);

        firstOperand = resultStr;
        currentInput = "";
        operator = "";
    }

    private void onClearClick() {
        clearAll();
        updateDisplay();
    }

    private void clearAll() {
        currentInput = "";
        firstOperand = "";
        operator = "";
        newOperation = true;
    }

    private void updateDisplay() {
        if (currentInput.isEmpty() && firstOperand.isEmpty() && operator.isEmpty()) {
            tvDisplay.setText("0");
        } else if (!currentInput.isEmpty()) {
            tvDisplay.setText(currentInput);
        } else if (!firstOperand.isEmpty() && !operator.isEmpty()) {
            tvDisplay.setText(firstOperand + " " + operator);
        } else {
            tvDisplay.setText(firstOperand);
        }
    }
}