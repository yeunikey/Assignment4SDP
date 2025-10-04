package dev.yeunikey.shape;

import dev.yeunikey.renderer.interfaces.Renderer;

/**
 * A Refined Abstraction, extending Shape.
 * It adds shape-specific data (radius) and implements the delegation logic for drawing.
 */
public class Circle extends Shape {

    private final double radius;

    /**
     * Constructs a Circle, bridging it to a specific Renderer.
     * @param renderer The renderer implementation.
     * @param radius The radius of the circle.
     */
    public Circle(Renderer renderer, double radius) {
        super(renderer);
        this.radius = radius;
    }

    /**
     * Implements the core drawing operation by delegating to the contained Renderer.
     * This is the "bridge" in action.
     */
    @Override
    public void draw() {
        renderer.renderCircle(radius);
    }

    /**
     * Calculates the area of the circle.
     */
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

}