// CMSC 330 Advanced Programming Languages
// Project 1 Skeleton
// Student: Eric Sampson
// Date: September 8, 2025
// Description: This file defines the Parallelogram class that extends SolidPolygon and
//              creates a parallelogram shape with slanted sides using two points and an offset.

import java.awt.*;

// Class that defines a solid parallelogram

class Parallelogram extends SolidPolygon {

    // Constructor that initializes the vertices of the parallelogram

    public Parallelogram(Color color, Point upperLeft, Point lowerRight, int xOffset) {
        super(color, 4);
        int width = lowerRight.x - upperLeft.x;
        int[] x_points = {upperLeft.x, upperLeft.x + width, upperLeft.x + width - xOffset, upperLeft.x - xOffset};
        int[] y_points = {upperLeft.y, upperLeft.y, lowerRight.y, lowerRight.y};
        createPolygon(x_points, y_points);
    }
}