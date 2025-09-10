// CMSC 330 Advanced Programming Languages
// Project 1 Skeleton
// Student: Eric Sampson
// Date: September 8, 2025
// Description: This file defines the RegularPolygon class that extends SolidPolygon and
//              creates a regular polygon with a specified number of sides and radius.

import java.awt.*;

// Class that defines a solid regular polygon

class RegularPolygon extends SolidPolygon {

    // Constructor that initializes the vertices of the regular polygon

    public RegularPolygon(Color color, Point center, int sides, int radius) {
        super(color, sides);
        int[] x_points = new int[sides];
        int[] y_points = new int[sides];

        for (int i = 0; i < sides; i++) {
            double angle = 2.0 * Math.PI * i / sides;
            x_points[i] = center.x + (int)(radius * Math.cos(angle));
            y_points[i] = center.y + (int)(radius * Math.sin(angle));
        }
        createPolygon(x_points, y_points);
    }
}