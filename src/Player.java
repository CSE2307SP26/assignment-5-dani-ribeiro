import edu.princeton.cs.introcs.StdDraw;

public class Player {
    private double POSITION_X;
    private double POSITION_Y;
    private final double RADIUS;

    public Player(double x, double y, double radius) {
        this.POSITION_X = x;
        this.POSITION_Y = y;
        this.RADIUS = radius;
    }

    public void move(double dx, double dy) {
        POSITION_X += dx;
        POSITION_Y += dy;
    }

    public void clampPosition(double minX, double maxX, double minY, double maxY) {
        POSITION_X = Math.max(minX, Math.min(maxX, POSITION_X));
        POSITION_Y = Math.max(minY, Math.min(maxY, POSITION_Y));
    }

    public void setPosition(double x, double y) {
        this.POSITION_X = x;
        this.POSITION_Y = y;
    }

    public double getPositionX() { return POSITION_X; }
    public double getPositionY() { return POSITION_Y; }
    public double getRadius() { return RADIUS; }

    public void draw() {
        StdDraw.filledCircle(POSITION_X, POSITION_Y, RADIUS);
    }
}