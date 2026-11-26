
package lt.vcd;

/**
 * Represents a line between two points.
 */
public class Line {

    // Attributes
    private Point p1;
    private Point p2;

    // Default constructor
    public Line() {
        this.p1 = new Point(0, 0);
        this.p2 = new Point(0, 0);
    }

    // Parameterized constructor
    public Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    // Getter for p1
    public Point getP1() {
        return p1;
    }

    // Setter for p1
    public void setP1(Point p1) {
        this.p1 = p1;
    }

    // Getter for p2
    public Point getP2() {
        return p2;
    }

    // Setter for p2
    public void setP2(Point p2) {
        this.p2 = p2;
    }

    // Display starting and ending points
    @Override
    public String toString() {
        return "Line from " + p1 + " to " + p2;
    }

    // Calculate line length
    public double length() {
        return p1.distance(p2);
    }

    // Test the Line class
    public static void main(String[] args) {

        Point start = new Point(2, 3);
        Point end = new Point(6, 6);

        Line line = new Line(start, end);

        System.out.println("Line: " + line);
        System.out.println("Line length: " + line.length());

        // Test default constructor
        Line line2 = new Line();

        System.out.println("Default line: " + line2);
        System.out.println("Default line length: " + line2.length());
    }
}
