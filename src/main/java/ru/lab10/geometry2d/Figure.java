package ru.lab10.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Figure {
    protected Point position;
    protected Color color;

    protected Figure(Point position, Color color) {
        this.position = position;
        this.color = color;
    }

    public abstract void draw(GraphicsContext gc);

    public abstract boolean contains(double x, double y);

    public void moveBy(double dx, double dy) {
        position.x += dx;
        position.y += dy;
    }

    public void setPosition(double x, double y) {
        position.x = x;
        position.y = y;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Color getColor() {
        return color;
    }
}