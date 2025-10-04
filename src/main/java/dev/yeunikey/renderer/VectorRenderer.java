package dev.yeunikey.renderer;

import dev.yeunikey.renderer.interfaces.Renderer;

/**
 * A Concrete Implementation of the Renderer interface.
 * It uses a vector-based mechanism (e.g., SVG, drawing primitives) for rendering.
 */
public class VectorRenderer implements Renderer {

    /**
     * Renders a circle using vector graphics logic.
     * @param radius The radius of the circle.
     */
    @Override
    public void renderCircle(double radius) {
        System.out.println("Rendering Circle of radius " + radius + " using VECTOR graphics.");
    }

    /**
     * Renders a square using vector graphics logic.
     * @param side The side length of the square.
     */
    @Override
    public void renderSquare(double side) {
        System.out.println("Rendering Square of side " + side + " using VECTOR graphics.");
    }

}

