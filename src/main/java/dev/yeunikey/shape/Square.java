package dev.yeunikey.shape;

import dev.yeunikey.renderer.interfaces.Renderer;

/**
 * A Refined Abstraction, extending Shape.
 * It adds shape-specific data (side length) and implements the delegation logic for drawing.
 */
public class Square extends Shape {

    private final double side;

    /**
     * Constructs a Square, bridging it to a specific Renderer.
     * @param renderer The renderer implementation.
     * @param side The side length of the square.
     */
    public Square(Renderer renderer, double side) {
        super(renderer); // Delegate renderer assignment to the parent Shape class
        // Clean Code Principle: Immutability (Side is final).
        this.side = side;
    }

    /**
     * Implements the core drawing operation by delegating to the contained Renderer.
     * This is the "bridge" in action.
     */
    @Override
    public void draw() {
        // Delegate the actual drawing implementation to the Renderer object.
        renderer.renderSquare(side);
    }

    /**
     * Calculates the area of the square.
     */
    @Override
    public double calculateArea() {
        return side * side;
    }

}
