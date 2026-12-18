package ru.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Circle extends Figure {
    private final double radius;

    public Circle(Point center, double radius, Color color) {
        super(center, color);
        this.radius = radius;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillOval(position.x - radius, position.y - radius, radius * 2, radius * 2);
    }

    @Override
    public boolean contains(double x, double y) {
        double dx = x - position.x;
        double dy = y - position.y;
        return dx * dx + dy * dy <= radius * radius;
    }

    public double getRadius() {
        return radius;
    }
}