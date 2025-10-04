package dev.yeunikey.renderer;

import dev.yeunikey.renderer.interfaces.Renderer;

/**
 * A Concrete Implementation of the Renderer interface.
 * It uses a raster-based mechanism (e.g., pixel grid, bitmap) for rendering.
 */
public class RasterRenderer implements Renderer {

    /**
     * Renders a circle using raster graphics logic.
     * @param radius The radius of the circle.
     */
    @Override
    public void renderCircle(double radius) {
        System.out.println("Rendering Circle of radius " + radius + " using RASTER graphics.");
    }

    /**
     * Renders a square using raster graphics logic.
     * @param side The side length of the square.
     */
    @Override
    public void renderSquare(double side) {
        System.out.println("Rendering Square of side " + side + " using RASTER graphics.");
    }

}
