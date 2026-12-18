package ru.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle extends Figure {
    private final double width;
    private final double height;

    public Rectangle(Point topLeft, double width, double height, Color color) {
        super(topLeft, color);
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillRect(position.x, position.y, width, height);
    }

    @Override
    public boolean contains(double x, double y) {
        return x >= position.x && x <= position.x + width
                && y >= position.y && y <= position.y + height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}