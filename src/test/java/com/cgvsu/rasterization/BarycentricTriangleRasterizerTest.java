package com.cgvsu.rasterization;

import javafx.scene.paint.Color;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BarycentricTriangleRasterizerTest {

    @Test
    void vertexWeightsAreUnitVectors() {
        Triangle triangle = new Triangle(
                new ColorPoint(0, 0, Color.RED),
                new ColorPoint(10, 0, Color.GREEN),
                new ColorPoint(0, 10, Color.BLUE)
        );

        BarycentricCoordinates atA = BarycentricCoordinates.compute(new Point2D(0, 0), triangle);
        assertTrue(atA.isInsideOrOnEdge());
        assertEquals(1.0, atA.getAlpha(), 1e-6);
        assertEquals(0.0, atA.getBeta(), 1e-6);
        assertEquals(0.0, atA.getGamma(), 1e-6);
    }

    @Test
    void outsidePointIsRejected() {
        Triangle triangle = new Triangle(
                new ColorPoint(0, 0, Color.RED),
                new ColorPoint(10, 0, Color.GREEN),
                new ColorPoint(0, 10, Color.BLUE)
        );

        BarycentricCoordinates outside = BarycentricCoordinates.compute(new Point2D(20, 20), triangle);
        assertFalse(outside.isInsideOrOnEdge());
    }

    @Test
    void collinearTriangleIsMarkedInvalid() {
        Triangle degenerate = new Triangle(
                new ColorPoint(0, 0, Color.RED),
                new ColorPoint(5, 5, Color.GREEN),
                new ColorPoint(10, 10, Color.BLUE)
        );

        BarycentricCoordinates bc = BarycentricCoordinates.compute(new Point2D(5, 5), degenerate);
        assertFalse(bc.isValid());
        assertFalse(bc.isInsideOrOnEdge());
    }

    @Test
    void nullVerticesThrow() {
        ColorPoint p = new ColorPoint(0, 0, Color.RED);
        assertThrows(IllegalArgumentException.class, () -> new Triangle(null, p, p));
    }
}