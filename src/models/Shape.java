package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double sum = 0;
        for (int i = 0; i < points.size() - 1; i++) {
            sum += points.get(i).distance(points.get(i + 1));
        }
        sum += points.get(points.size() - 1).distance(points.get(0));
        return sum;
    }

    public double getAverageSide() {
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double max = points.get(points.size() - 1).distance(points.get(0));
        for (int i = 0; i < points.size() - 1; i++) {
            double side = points.get(i).distance(points.get(i + 1));
            if (side > max) {
                max = side;
            }
        }
        return max;
    }
}