package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.util.Stack;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    TextView resultTV, solutionTV;
    MaterialButton button_C, button_BrackOpen, button_BrackClose;
    MaterialButton button_Devide, button_Multiply, button_Plus, button_Minus, button_Equals;
    MaterialButton button_0, button_1, button_2, button_3, button_4, button_5, button_6, button_7, button_8, button_9;
    MaterialButton button_AC, button_Dot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        resultTV = findViewById(R.id.result_tv);
        solutionTV = findViewById(R.id.solution_tv);


        AssignId(R.id.button_c);
        AssignId(R.id.button_open_bracket);
        AssignId(R.id.button_close_bracket);
        AssignId(R.id.button_devide);
        AssignId(R.id.button_multiply);
        AssignId(R.id.button_plus);
        AssignId(R.id.button_minus);
        AssignId(R.id.button_equals);
        AssignId(R.id.button_0);
        AssignId(R.id.button_1);
        AssignId(R.id.button_2);
        AssignId(R.id.button_3);
        AssignId(R.id.button_4);
        AssignId(R.id.button_5);
        AssignId(R.id.button_6);
        AssignId(R.id.button_7);
        AssignId(R.id.button_8);
        AssignId(R.id.button_9);
        AssignId(R.id.button_ac);
        AssignId(R.id.button_dot);
    }

    void AssignId(int id){
        MaterialButton btn = findViewById(id);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        MaterialButton button = (MaterialButton) v;
        String buttonText = button.getText().toString();
        String dataToCalculate = solutionTV.getText().toString();

        switch (buttonText) {
            case "AC":
                solutionTV.setText("");
                resultTV.setText("0");
                return;
            case "=":
                if (dataToCalculate.isEmpty()) return;
                String finalResult = getResult(dataToCalculate);
                solutionTV.setText(finalResult);
                resultTV.setText(finalResult);
                return;
            case "C":
                if (dataToCalculate.isEmpty()) return;
                dataToCalculate = dataToCalculate.substring(0, dataToCalculate.length() - 1);
                break;
            default:
                dataToCalculate = dataToCalculate + buttonText;
                break;
        }
        solutionTV.setText(dataToCalculate);
    }

    String getResult(String data){
        try{
            Stack<Double> numbs = new Stack<>();
            Stack<Character> operators = new Stack<>();
            double num = 0;
            boolean buildingNumber = false;
            boolean isDecimal = false;
            double decimalPlace = 0.1;

            for(int i = 0; i < data.length(); i++){
                char c = data.charAt(i);
                if (Character.isDigit(c)) {
                    if (isDecimal) {
                        num = num + (c - '0') * decimalPlace;
                        decimalPlace *= 0.1;
                    } else {
                        num = num * 10 + (c - '0');
                    }
                    buildingNumber = true;
                } else if (c == '.') {
                    isDecimal = true;
                    buildingNumber = true;
                } else {
                    if (buildingNumber) {
                        numbs.push(num);
                        num = 0;
                        buildingNumber = false;
                        isDecimal = false;
                        decimalPlace = 0.1;
                    }

                    if (c == '(') {
                        operators.push(c);
                    } else if (c == ')') {
                        while (!operators.isEmpty() && operators.peek() != '(') {
                            evaluate(numbs, operators);
                        }
                        if (!operators.isEmpty()) {
                            operators.pop();
                        }
                    } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                        while (!operators.isEmpty() &&
                                operators.peek() != '(' &&
                                precedence(operators.peek()) >= precedence(c)) {
                            evaluate(numbs, operators);
                        }
                        operators.push(c);
                    }
                }
            }
            if (buildingNumber) numbs.push(num);
            while (!operators.isEmpty()) {
                evaluate(numbs, operators);
            }
            if (numbs.isEmpty()) return "0";
            double result = numbs.pop();
            return formatResult(result);

        } catch (Exception e) {
            return "Error !";
        }
    }

    private void evaluate(Stack<Double> numbs, Stack<Character> operators) {
        if (numbs.size() < 2 || operators.isEmpty()) return;
        double second = numbs.pop();
        double first = numbs.pop();
        char op = operators.pop();

        double result = 0;
        if (op == '+') result = first + second;
        else if (op == '-') result = first - second;
        else if (op == '*') result = first * second;
        else if (op == '/') {
            if (second == 0) {
                throw new ArithmeticException("Division by zero");
            }
            result = first / second;
        }
        numbs.push(result);
    }

    private String formatResult(double result) {
        if (result == Math.floor(result) && !Double.isInfinite(result)) return String.format("%.0f", result);
        String formatted = String.format("%.10f", result);
        formatted = formatted.replaceAll("0+$", "");
        formatted = formatted.replaceAll("\\.$", "");
        return formatted;
    }

    private int precedence(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }
}