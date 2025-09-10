// CMSC 330 Advanced Programming Languages
// Project 1 Skeleton
// Student: Eric Sampson
// Date: September 8, 2025
// Description: This file defines the Text class that extends Image and
//              renders text strings at specified locations using drawString.

import java.awt.*;

// Class that defines a text object

class Text extends Image {

    private Point location;
    private String text;

    // Constructor that initializes the text object

    public Text(Color color, Point location, String text) {
        super(color);
        this.location = location;
        this.text = text;
    }

    // Draws the text

    @Override
    public void draw(Graphics graphics) {
        colorDrawing(graphics);
        graphics.drawString(text, location.x, location.y);
    }
}