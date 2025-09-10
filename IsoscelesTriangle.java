// CMSC 330 Advanced Programming Languages
// Project 1 Skeleton
// Student: Eric Sampson
// Date: September 8, 2025
// Description: This file defines the IsoscelesTriangle class that extends SolidPolygon and
//              creates an isosceles triangle with the top vertex at a specified point.

import java.awt.*;

// Class that defines a solid isosceles triangle

class IsoscelesTriangle extends SolidPolygon {

    // Constructor that initializes the vertices of the isosceles triangle

    public IsoscelesTriangle(Color color, Point topVertex, int height, int width) {
        super(color, 3);
        int[] x_points = {topVertex.x, topVertex.x - width/2, topVertex.x + width/2};
        int[] y_points = {topVertex.y, topVertex.y + height, topVertex.y + height};
        createPolygon(x_points, y_points);
    }
}