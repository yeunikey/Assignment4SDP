package dev.yeunikey;

import dev.yeunikey.renderer.RasterRenderer;
import dev.yeunikey.renderer.VectorRenderer;
import dev.yeunikey.renderer.interfaces.Renderer;
import dev.yeunikey.shape.Circle;
import dev.yeunikey.shape.Shape;
import dev.yeunikey.shape.Square;

import java.util.ArrayList;
import java.util.List;

/**
 * Driver class to demonstrate the Bridge pattern implementation.
 * It shows how shapes (Abstraction) can be configured with different
 * renderers (Implementation) at runtime.
 */
public class Main {

    static void main(String[] args) {

        Renderer vectorRenderer = new VectorRenderer();
        Renderer rasterRenderer = new RasterRenderer();

        // A Circle drawn using Vector graphics
        Shape vectorCircle = new Circle(vectorRenderer, 10.0);

        // A Square drawn using Raster graphics
        Shape rasterSquare = new Square(rasterRenderer, 5.0);

        // A Circle drawn using Raster graphics (showing the dynamic change)
        Shape rasterCircle = new Circle(rasterRenderer, 3.5);

        // 3. Store shapes in a collection (polymorphism at the Abstraction level)
        List<Shape> shapes = new ArrayList<>();
        shapes.add(vectorCircle);
        shapes.add(rasterSquare);
        shapes.add(rasterCircle);

        System.out.println("=-- Drawing Shapes (Bridge Demonstration) --=");

        // 4. Iterate and call the high-level operation 'draw()'
        for (Shape shape : shapes) {
            shape.draw();
            System.out.printf("Area: %.2f\n", shape.calculateArea());
        }

    }
}
