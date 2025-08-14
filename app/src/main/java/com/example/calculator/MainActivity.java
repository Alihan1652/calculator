package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView tvInput;
    String input = "";
    double firstNum = 0;
    String operator = "";
    boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvInput = findViewById(R.id.tvInput);

        setNumberListeners();
        setOperationListeners();
    }

    private void setNumberListeners() {
        int[] numberIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        };

        View.OnClickListener listener = view -> {
            Button b = (Button) view;
            if (isNewOp) {
                input = "";
                isNewOp = false;
            }
            input += b.getText().toString();
            tvInput.setText(input);
        };

        for (int id : numberIds) {
            findViewById(id).setOnClickListener(listener);
        }
    }

    private void setOperationListeners() {
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            input = "";
            operator = "";
            firstNum = 0;
            tvInput.setText("0");
            isNewOp = true;
        });

        findViewById(R.id.btnPlus).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnMinus).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("*"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("/"));

        findViewById(R.id.btnEqual).setOnClickListener(v -> calculate());

        findViewById(R.id.btnSign).setOnClickListener(v -> {
            if (!input.isEmpty()) {
                if (input.startsWith("-")) {
                    input = input.substring(1);
                } else {
                    input = "-" + input;
                }
                tvInput.setText(input);
            }
        });

        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!input.isEmpty()) {
                double val = Double.parseDouble(input) / 100;
                input = String.valueOf(val);
                tvInput.setText(input);
            }
        });
    }

    private void setOperator(String op) {
        if (!input.isEmpty()) {
            firstNum = Double.parseDouble(input);
            operator = op;
            input = "";
            isNewOp = false;
        }
    }

    private void calculate() {
        if (!input.isEmpty() && !operator.isEmpty()) {
            double secondNum = Double.parseDouble(input);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNum + secondNum;
                    break;
                case "-":
                    result = firstNum - secondNum;
                    break;
                case "*":
                    result = firstNum * secondNum;
                    break;
                case "/":
                    if (secondNum != 0)
                        result = firstNum / secondNum;
                    else {
                        input = "Error";
                        tvInput.setText(input);
                        return;
                    }
                    break;
            }

            input = String.valueOf(result);
            tvInput.setText(input);
            isNewOp = true;
        }
    }
}