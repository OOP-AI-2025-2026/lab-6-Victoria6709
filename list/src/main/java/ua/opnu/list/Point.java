package ua.opnu.list;

interface Movable {
    void setX(double x);
    void setY(double y);
    double getX();
    double getY();

    void moveTo(double x, double y);
}

public class Point implements Movable {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public void setX(double x) {
        this.x = x;
    }

    @Override
    public void setY(double y) {
        this.y = y;
    }

    @Override
    public double getX() {
        return x;
    }

    @Override
    public double getY() {
        return y;
    }

    @Override
    public void moveTo(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void printCoordinates() {
        System.out.println("Point is at (" + x + ", " + y + ")");
    }
}
public class Main {
    public static void main(String[] args) {
        Point p = new Point(3.0, 7.0);
        p.printCoordinates();

        p.moveTo(6.5, 9.3);
        p.printCoordinates();
    }
}
