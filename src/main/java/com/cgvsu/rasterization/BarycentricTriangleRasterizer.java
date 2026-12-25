package com.cgvsu.rasterization;

import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public final class BarycentricTriangleRasterizer implements TriangleRasterizer {

    @Override
    public void fillTriangle(
            final PixelWriter pixelWriter,
            final int width,
            final int height,
            final Triangle triangle
    ) {
        if (pixelWriter == null || triangle == null || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Invalid rasterization arguments");
        }

        final Point2D a = triangle.getA().getPosition();
        final Point2D b = triangle.getB().getPosition();
        final Point2D c = triangle.getC().getPosition();

        final int minX = Math.max(0, Math.min(a.getX(), Math.min(b.getX(), c.getX())));
        final int maxX = Math.min(width - 1, Math.max(a.getX(), Math.max(b.getX(), c.getX())));
        final int minY = Math.max(0, Math.min(a.getY(), Math.min(b.getY(), c.getY())));
        final int maxY = Math.min(height - 1, Math.max(a.getY(), Math.max(b.getY(), c.getY())));

        final Color ca = triangle.getA().getColor();
        final Color cb = triangle.getB().getColor();
        final Color cc = triangle.getC().getColor();

        for (int y = minY; y <= maxY; y++) {
            for (int x = minX; x <= maxX; x++) {
                final BarycentricCoordinates bc = BarycentricCoordinates.compute(new Point2D(x, y), triangle);
                if (!bc.isInsideOrOnEdge()) {
                    continue;
                }

                final double r = clamp01(bc.getAlpha() * ca.getRed() + bc.getBeta() * cb.getRed() + bc.getGamma() * cc.getRed());
                final double g = clamp01(bc.getAlpha() * ca.getGreen() + bc.getBeta() * cb.getGreen() + bc.getGamma() * cc.getGreen());
                final double bl = clamp01(bc.getAlpha() * ca.getBlue() + bc.getBeta() * cb.getBlue() + bc.getGamma() * cc.getBlue());
                final double op = clamp01(bc.getAlpha() * ca.getOpacity() + bc.getBeta() * cb.getOpacity() + bc.getGamma() * cc.getOpacity());

                pixelWriter.setColor(x, y, new Color(r, g, bl, op));
            }
        }
    }

    private double clamp01(final double value) {
        if (value < 0.0) {
            return 0.0;
        }
        if (value > 1.0) {
            return 1.0;
        }
        return value;
    }
}