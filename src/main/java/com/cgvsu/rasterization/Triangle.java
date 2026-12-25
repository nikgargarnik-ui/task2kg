package com.cgvsu.rasterization;

public final class Triangle {
    private final ColorPoint a;
    private final ColorPoint b;
    private final ColorPoint c;

    public Triangle(final ColorPoint a, final ColorPoint b, final ColorPoint c) {
        if (a == null || b == null || c == null) {
            throw new IllegalArgumentException("Triangle vertices must not be null");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public ColorPoint getA() {
        return a;
    }

    public ColorPoint getB() {
        return b;
    }

    public ColorPoint getC() {
        return c;
    }
}