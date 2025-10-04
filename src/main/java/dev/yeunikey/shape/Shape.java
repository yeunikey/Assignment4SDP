package dev.yeunikey.shape;

import dev.yeunikey.renderer.interfaces.Renderer;

/**
 * The Abstraction class in the Bridge pattern.
 * It contains a reference to the Implementation (Renderer) and delegates drawing calls to it.
 * This class defines the high-level interface for shapes.
 *
 * Clean Code Principle: Meaningful Names (Shape, Renderer, draw, constructor clearly defines its purpose).
 */
public abstract class Shape {

    protected final Renderer renderer;

    /**
     * Constructor establishes the bridge by taking a Renderer object.
     * @param renderer The specific renderer implementation to use for this shape.
     */
    protected Shape(Renderer renderer) {
        // Clean Code Principle: Immutability (The renderer reference is final).
        this.renderer = renderer;
    }

    /**
     * The core operation defined by the Abstraction.
     * This method is implemented by the concrete shapes to delegate to the renderer.
     */
    public abstract void draw();

    /**
     * Additional utility method for shapes.
     * The separation ensures that Shape is responsible for its high-level behavior (SRP).
     */
    public abstract double calculateArea();

}