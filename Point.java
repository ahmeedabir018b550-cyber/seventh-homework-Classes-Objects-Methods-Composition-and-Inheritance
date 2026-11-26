
package lt.vcd;

/**
 * Represents a point in a two-dimensional space.
 */
public class Point {

    // Attributes
    private int x;
    private int y;

    // Parameterized constructor
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Getter for x
    public int getX() {
        return x;
    }

    // Setter for x
    public void setX(int x) {
        this.x = x;
    }

    // Getter for y
    public int getY() {
        return y;
    }

    // Setter for y
    public void setY(int y) {
        this.y = y;
    }

    // Calculate distance from origin (0, 0)
    public double distanceFromOrigin() {
        return Math.sqrt((double) x * x + (double) y * y);
    }

    // Move the point by dx and dy
    public void translate(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    // Display point coordinates
    @Override
    public String toString() {
        return "[" + x + "," + y + "]";
    }

    // Calculate distance between two points
    public double distance(Point p) {
        int dx = this.x - p.x;
        int dy = this.y - p.y;

        return Math.sqrt((double) dx * dx + (double) dy * dy);
    }

    // Update coordinates
    public void setLocation(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Test the Point class
    public static void main(String[] args) {

        Point p1 = new Point(5, 3);

        System.out.println("Original point: " + p1);

        System.out.println("Distance from origin: "
                + p1.distanceFromOrigin());

        p1.translate(2, 1);

        System.out.println("After translation: " + p1);

        Point p2 = new Point(3, 4);

        System.out.println("Second point: " + p2);

        System.out.println("Distance between points: "
                + p1.distance(p2));

        p1.setLocation(10, 20);

        System.out.println("After setLocation: " + p1);

        System.out.println("X coordinate: " + p1.getX());
        System.out.println("Y coordinate: " + p1.getY());
    }
}
