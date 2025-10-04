package dev.yeunikey.renderer.interfaces;

/**
 * The Implementation interface in the Bridge pattern.
 * It declares methods for primitive rendering operations that the Abstraction (Shape)
 * will delegate to. This separates the rendering mechanism from the shape definition.
 */
public interface Renderer {

    /**
     * Renders a circle of a specific size.
     * @param radius The radius of the circle to render.
     */
    void renderCircle(double radius);

    /**
     * Renders a square of a specific size.
     * @param side The side length of the square to render.
     */
    void renderSquare(double side);

}
