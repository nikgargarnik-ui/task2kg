package com.cgvsu.rasterization;

import javafx.scene.image.PixelWriter;

public interface TriangleRasterizer {
    void fillTriangle(PixelWriter pixelWriter, int width, int height, Triangle triangle);
}