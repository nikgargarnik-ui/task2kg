package com.cgvsu.rasterizationfxapp;

import com.cgvsu.rasterization.BarycentricTriangleRasterizer;
import com.cgvsu.rasterization.ColorPoint;
import com.cgvsu.rasterization.Point2D;
import com.cgvsu.rasterization.Triangle;
import com.cgvsu.rasterization.TriangleRasterizer;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.image.PixelWriter;
import javafx.scene.layout.AnchorPane;
import javafx.scene.paint.Color;

public class RasterizationController {

    @FXML
    AnchorPane anchorPane;
    @FXML
    private Canvas canvas;

    private final TriangleRasterizer triangleRasterizer = new BarycentricTriangleRasterizer();

    @FXML
    private void initialize() {
        anchorPane.prefWidthProperty().addListener((ov, oldValue, newValue) -> {
            canvas.setWidth(newValue.doubleValue());
            renderScene();
        });
        anchorPane.prefHeightProperty().addListener((ov, oldValue, newValue) -> {
            canvas.setHeight(newValue.doubleValue());
            renderScene();
        });

        renderScene();
    }

    private void renderScene() {
        final PixelWriter pixelWriter = canvas.getGraphicsContext2D().getPixelWriter();
        final int width = (int) canvas.getWidth();
        final int height = (int) canvas.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        // Классический RGB-треугольник
        triangleRasterizer.fillTriangle(pixelWriter, width, height, new Triangle(
                new ColorPoint(new Point2D(120, 460), Color.RED),
                new ColorPoint(new Point2D(360, 120), Color.BLUE),
                new ColorPoint(new Point2D(620, 440), Color.LIME)
        ));

        // Треугольник с частичным выходом за границы холста и другим порядком вершин
        triangleRasterizer.fillTriangle(pixelWriter, width, height, new Triangle(
                new ColorPoint(new Point2D(760, 80), Color.GOLD),
                new ColorPoint(new Point2D(540, 140), Color.MAGENTA),
                new ColorPoint(new Point2D(660, 290), Color.CYAN)
        ));

        // Вырожденный (коллинеарный) треугольник — не должен падать
        triangleRasterizer.fillTriangle(pixelWriter, width, height, new Triangle(
                new ColorPoint(new Point2D(50, 50), Color.BLACK),
                new ColorPoint(new Point2D(100, 50), Color.BLACK),
                new ColorPoint(new Point2D(150, 50), Color.BLACK)
        ));
    }
}