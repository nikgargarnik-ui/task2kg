package com.cgvsu.rasterization;

import javafx.scene.paint.Color;

public final class ColorPoint {
    private final Point2D position;
    private final Color color;

    public ColorPoint(final Point2D position, final Color color) {
        if (position == null || color == null) {
            throw new IllegalArgumentException("position and color must not be null");
        }
        this.position = position;
        this.color = color;
    }

    public ColorPoint(final int x, final int y, final Color color) {
        this(new Point2D(x, y), color);
    }

    public Point2D getPosition() {
        return position;
    }

    public Color getColor() {
        return color;
    }
}