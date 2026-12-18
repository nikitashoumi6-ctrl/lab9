package ru.lab10.figures;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FiguresApp extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ru/lab10/figures/figures.fxml"));
        Scene scene = new Scene(loader.load(), 600, 450);
        stage.setTitle("Геометрические фигуры");
        stage.setMinWidth(450);
        stage.setMinHeight(350);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}