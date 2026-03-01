package edu.uoc.ds.adt.util;

public class SpiralGenerator {

    public static Point[] generate(double a, double b, double thetaMax, double step) {
        //Calculate numPoints
        int numPoints = (int) Math.round(thetaMax / step) + 1;
        Point[] res = new Point[numPoints];

        for (int i = 0; i < numPoints; i++) {
            double theta = i * step;
            double r = a + b * theta;
            double x = r * Math.cos(theta);
            double y = r * Math.sin(theta);
            res[i] = new Point(x, y);
        }

        return res;
    }
}