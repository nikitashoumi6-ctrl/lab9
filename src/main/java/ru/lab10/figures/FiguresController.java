package ru.lab10.figures;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import ru.lab10.geometry2d.Circle;
import ru.lab10.geometry2d.Figure;
import ru.lab10.geometry2d.Point;
import ru.lab10.geometry2d.Rectangle;
import ru.lab10.geometry2d.Triangle;

import java.util.Random;

public class FiguresController {

    @FXML private Canvas canvas;
    @FXML private StackPane canvasPane;

    private final ObservableList<Figure> figures = FXCollections.observableArrayList();
    private final Random rnd = new Random();

    private Figure dragging;
    private double dragOffX, dragOffY;

    @FXML
    private void initialize() {
        canvas.widthProperty().bind(canvasPane.widthProperty());
        canvas.heightProperty().bind(canvasPane.heightProperty());
        canvas.widthProperty().addListener((o, ov, nv) -> redraw());
        canvas.heightProperty().addListener((o, ov, nv) -> redraw());

        canvas.setOnMousePressed(this::onPressed);
        canvas.setOnMouseDragged(this::onDragged);
        canvas.setOnMouseReleased(this::onReleased);
        canvas.setOnMouseClicked(this::onClicked);
    }

    private Color randomColor() {
        return Color.color(rnd.nextDouble(), rnd.nextDouble(), rnd.nextDouble());
    }

    private double rand(double min, double max) {
        return min + rnd.nextDouble() * (max - min);
    }

    @FXML
    private void onAddCircle(ActionEvent e) {
        double r = rand(20, 60);
        double x = rand(r, Math.max(r, canvas.getWidth() - r));
        double y = rand(r, Math.max(r, canvas.getHeight() - r));
        figures.add(new Circle(new Point(x, y), r, randomColor()));
        redraw();
    }

    @FXML
    private void onAddRectangle(ActionEvent e) {
        double w = rand(40, 140);
        double h = rand(40, 120);
        double x = rand(0, Math.max(0, canvas.getWidth() - w));
        double y = rand(0, Math.max(0, canvas.getHeight() - h));
        figures.add(new Rectangle(new Point(x, y), w, h, randomColor()));
        redraw();
    }

    @FXML
    private void onAddTriangle(ActionEvent e) {
        double s = rand(40, 120);
        double x = rand(s / 2, Math.max(s / 2, canvas.getWidth() - s / 2));
        double y = rand(s / 2, Math.max(s / 2, canvas.getHeight() - s / 2));
        figures.add(new Triangle(new Point(x, y), s, randomColor()));
        redraw();
    }

    @FXML
    private void onClear(ActionEvent e) {
        figures.clear();
        redraw();
    }

    private Figure pick(double x, double y) {
        for (int i = figures.size() - 1; i >= 0; i--) {
            if (figures.get(i).contains(x, y)) return figures.get(i);
        }
        return null;
    }

    private void onPressed(javafx.scene.input.MouseEvent ev) {
        if (ev.getButton() != MouseButton.PRIMARY) return;
        Figure f = pick(ev.getX(), ev.getY());
        if (f != null) {
            figures.remove(f);
            figures.add(f);
            dragging = f;
            dragOffX = ev.getX() - f.position.x;
            dragOffY = ev.getY() - f.position.y;
            redraw();
        }
    }

    private void onDragged(javafx.scene.input.MouseEvent ev) {
        if (dragging == null) return;
        dragging.setPosition(ev.getX() - dragOffX, ev.getY() - dragOffY);
        redraw();
    }

    private void onReleased(javafx.scene.input.MouseEvent ev) {
        dragging = null;
    }

    private void onClicked(javafx.scene.input.MouseEvent ev) {
        if (ev.getButton() != MouseButton.SECONDARY) return;
        Figure f = pick(ev.getX(), ev.getY());
        if (f != null) {
            f.setColor(randomColor());
            redraw();
        }
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        for (Figure f : figures) {
            f.draw(gc);
        }
    }
}