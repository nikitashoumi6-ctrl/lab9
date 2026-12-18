package ru.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Triangle extends Figure {
    private final double size;

    public Triangle(Point center, double size, Color color) {
        super(center, color);
        this.size = size;
    }

    @Override
    public void draw(GraphicsContext gc) {
        double half = size / 2.0;
        double[] xs = { position.x, position.x - half, position.x + half };
        double[] ys = { position.y - half, position.y + half, position.y + half };
        gc.setFill(color);
        gc.fillPolygon(xs, ys, 3);
    }

    @Override
    public boolean contains(double x, double y) {
        double half = size / 2.0;
        return x >= position.x - half && x <= position.x + half
                && y >= position.y - half && y <= position.y + half;
    }

    public double getSize() {
        return size;
    }
}