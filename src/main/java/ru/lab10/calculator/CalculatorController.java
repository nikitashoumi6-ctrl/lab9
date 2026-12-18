package ru.lab10.calculator;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class CalculatorController {

    @FXML
    private TextField display;

    private double accumulator = 0;   //накопленный результат
    private String pendingOp = null;  //ожидает вторая операнда
    private String current = "";      //текущее вводимое число
    private boolean startNew = true;  //следующая цифра начинает число заново
    private boolean errorState = false;

    @FXML
    private void initialize() {
        updateDisplay();
        // клавиатура
        Platform.runLater(() -> {
            Scene scene = display.getScene();
            if (scene != null) {
                scene.setOnKeyPressed(this::onKey);
            }
        });
    }

    //ввод цифр
    @FXML
    private void onDigit(ActionEvent e) {
        if (errorState) reset();
        String d = ((Button) e.getSource()).getText();
        appendDigit(d);
    }

    private void appendDigit(String d) {
        if (startNew) {
            current = d;
            startNew = false;
        } else {
            if (current.equals("0")) {
                current = d;            //не допускаем ведущих нулей
            } else if (current.equals("-0")) {
                current = "-" + d;
            } else {
                if (current.replace("-", "").replace(".", "").length() < 15) {
                    current += d;
                }
            }
        }
        updateDisplay();
    }

    @FXML
    private void onDot(ActionEvent e) {
        if (errorState) reset();
        if (startNew) {
            current = "0.";
            startNew = false;
        } else if (!current.contains(".")) {
            current += ".";
        }
        updateDisplay();
    }

    @FXML
    private void onSign(ActionEvent e) {
        if (errorState) reset();
        if (startNew) {
            current = "-";
            startNew = false;
        } else if (current.startsWith("-")) {
            current = current.substring(1);
        } else {
            current = "-" + current;
        }
        updateDisplay();
    }

    @FXML
    private void onOperator(ActionEvent e) {
        if (errorState) return;
        String op = ((Button) e.getSource()).getText();
        applyOperator(op);
    }

    private void applyOperator(String op) {
        // пустое/неполное число перед оператором — игнорируем
        if (current.isEmpty() || current.equals("-")) {
            if (pendingOp != null) {
                pendingOp = op;
            }
            return;
        }
        if (pendingOp != null && !startNew) {
            if (!compute()) return;
        } else if (pendingOp != null && startNew) {
        }
        if (startNew) {
            current = String.valueOf(accumulator);
        }
        pendingOp = op;
        startNew = true;
        updateDisplay();
    }

    @FXML
    private void onEquals(ActionEvent e) {
        if (errorState) return;
        if (pendingOp == null) return;
        if (current.isEmpty() || current.equals("-")) return;
        compute();
        pendingOp = null;
        startNew = true;
        updateDisplay();
    }

    private boolean compute() {
        double b;
        try {
            b = Double.parseDouble(current);
        } catch (NumberFormatException ex) {
            return true;
        }
        double a = accumulator;
        double r;
        switch (pendingOp) {
            case "+" -> r = a + b;
            case "-" -> r = a - b;
            case "*" -> r = a * b;
            case "/" -> {
                if (b == 0) {
                    showError("Деление на ноль нереально");
                    return false;
                }
                r = a / b;
            }
            default -> { return true; }
        }
        accumulator = r;
        current = format(r);
        return true;
    }

    @FXML
    private void onClear(ActionEvent e) {
        reset();
        updateDisplay();
    }

    private void reset() {
        accumulator = 0;
        pendingOp = null;
        current = "";
        startNew = true;
        errorState = false;
    }

    private void showError(String msg) {
        errorState = true;
        reset();
        display.setText("Ошибка");
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private String format(double v) {
        if (v == Math.rint(v) && !Double.isInfinite(v) && Math.abs(v) < 1e15) {
            return String.valueOf((long) v);
        }
        return String.valueOf(v);
    }

    private void updateDisplay() {
        if (errorState) {
            display.setText("Ошибка");
            return;
        }
        if (startNew && current.isEmpty()) {
            display.setText(format(accumulator));
        } else if (current.isEmpty()) {
            display.setText("0");
        } else {
            display.setText(current);
        }
    }

    private void onKey(KeyEvent ev) {
        if (errorState) { reset(); }
        KeyCode c = ev.getCode();
        Character ch = ev.getCharacter();
        if (c == KeyCode.DIGIT0 || c == KeyCode.NUMPAD0) appendDigit("0");
        else if (c == KeyCode.DIGIT1 || c == KeyCode.NUMPAD1) appendDigit("1");
        else if (c == KeyCode.DIGIT2 || c == KeyCode.NUMPAD2) appendDigit("2");
        else if (c == KeyCode.DIGIT3 || c == KeyCode.NUMPAD3) appendDigit("3");
        else if (c == KeyCode.DIGIT4 || c == KeyCode.NUMPAD4) appendDigit("4");
        else if (c == KeyCode.DIGIT5 || c == KeyCode.NUMPAD5) appendDigit("5");
        else if (c == KeyCode.DIGIT6 || c == KeyCode.NUMPAD6) appendDigit("6");
        else if (c == KeyCode.DIGIT7 || c == KeyCode.NUMPAD7) appendDigit("7");
        else if (c == KeyCode.DIGIT8 || c == KeyCode.NUMPAD8) appendDigit("8");
        else if (c == KeyCode.DIGIT9 || c == KeyCode.NUMPAD9) appendDigit("9");
        else if (c == KeyCode.ADD) applyOperator("+");
        else if (c == KeyCode.SUBTRACT) applyOperator("-");
        else if (c == KeyCode.MULTIPLY) applyOperator("*");
        else if (c == KeyCode.DIVIDE) applyOperator("/");
        else if (c == KeyCode.ENTER || c == KeyCode.EQUALS) onEquals(null);
        else if (c == KeyCode.ESCAPE) onClear(null);
        else if (c == KeyCode.BACK_SPACE) {
            if (!startNew) {
                current = current.substring(0, Math.max(0, current.length() - 1));
                updateDisplay();
            }
        } else if (ch != null && ch == '.') {
            onDot(null);
        } else if (ch != null && (ch == '+' || ch == '-' || ch == '*' || ch == '/')) {
            applyOperator(ch.toString());
        } else {
            return;
        }
        ev.consume();
    }
}