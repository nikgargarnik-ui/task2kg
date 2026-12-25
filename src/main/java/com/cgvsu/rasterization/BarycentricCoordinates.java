package com.cgvsu.rasterization;

public final class BarycentricCoordinates {
    private static final double EPSILON = 1e-9;

    private final double alpha;
    private final double beta;
    private final double gamma;
    private final boolean valid;

    private BarycentricCoordinates(final double alpha, final double beta, final double gamma, final boolean valid) {
        this.alpha = alpha;
        this.beta = beta;
        this.gamma = gamma;
        this.valid = valid;
    }

    public static BarycentricCoordinates compute(final Point2D p, final Triangle triangle) {
        final double ax = triangle.getA().getPosition().getX();
        final double ay = triangle.getA().getPosition().getY();
        final double bx = triangle.getB().getPosition().getX();
        final double by = triangle.getB().getPosition().getY();
        final double cx = triangle.getC().getPosition().getX();
        final double cy = triangle.getC().getPosition().getY();
        final double px = p.getX();
        final double py = p.getY();

        final double detT = (by - cy) * (ax - cx) + (cx - bx) * (ay - cy);
        if (Math.abs(detT) < EPSILON) {
            return new BarycentricCoordinates(0.0, 0.0, 0.0, false);
        }

        final double alpha = ((by - cy) * (px - cx) + (cx - bx) * (py - cy)) / detT;
        final double beta = ((cy - ay) * (px - cx) + (ax - cx) * (py - cy)) / detT;
        final double gamma = 1.0 - alpha - beta;
        return new BarycentricCoordinates(alpha, beta, gamma, true);
    }

    public boolean isValid() {
        return valid;
    }

    public boolean isInsideOrOnEdge() {
        return valid
                && alpha >= -EPSILON
                && beta >= -EPSILON
                && gamma >= -EPSILON;
    }

    public double getAlpha() {
        return alpha;
    }

    public double getBeta() {
        return beta;
    }

    public double getGamma() {
        return gamma;
    }
}