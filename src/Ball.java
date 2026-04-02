import edu.princeton.cs.introcs.StdDraw;

public class Ball {
    private double POSITION_X;
    private double POSITION_Y;
    private double VELOCITY_X;
    private double VELOCITY_Y;
    private final double RADIUS;

    public Ball(double x, double y, double velocityX, double velocityY, double radius) {
        this.POSITION_X = x;
        this.POSITION_Y = y;
        this.VELOCITY_X = velocityX;
        this.VELOCITY_Y = velocityY;
        this.RADIUS = radius;
    }

    public static Ball randomBall(double radius, double minVelocity, double maxVelocity) {
        double POSITION_X = Math.random();
        double POSITION_Y = Math.random();
        double VELOCITY_X = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        double VELOCITY_Y = Math.random() * (maxVelocity - minVelocity) + minVelocity;
        return new Ball(POSITION_X, POSITION_Y, VELOCITY_X, VELOCITY_Y, radius);
    }

    public void move() {
        POSITION_X += VELOCITY_X;
        POSITION_Y += VELOCITY_Y;
    }

    public void bounceIfNeeded() {
        if (POSITION_X + RADIUS > 1 || POSITION_X - RADIUS < 0) {
            VELOCITY_X = -VELOCITY_X;
        }
        if (POSITION_Y + RADIUS > 1 || POSITION_Y - RADIUS < 0) {
            VELOCITY_Y = -VELOCITY_Y;
        }
    }

    public boolean collidesWith(Player player) {
        double dx = POSITION_X - player.getPositionX();
        double dy = POSITION_Y - player.getPositionY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < 2 * RADIUS;
    }
    public boolean collidesWith(Ball other) {
        double dx = POSITION_X - other.POSITION_X;
        double dy = POSITION_Y - other.POSITION_Y;
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance < 2 * RADIUS;
    }

    public void reverseVelocity() {
        VELOCITY_X = -VELOCITY_X;
        VELOCITY_Y = -VELOCITY_Y;
    }

    public void draw() {
        StdDraw.filledCircle(POSITION_X, POSITION_Y, RADIUS);
    }
}
