package ru.lab10.calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class CalculatorApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ru/lab10/calculator/calculator.fxml"));
        Scene scene = new Scene(loader.load(), 320, 420);
        stage.setTitle("Калькулятор");
        stage.setMinWidth(280);
        stage.setMinHeight(380);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}