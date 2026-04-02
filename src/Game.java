import java.awt.Color;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

import edu.princeton.cs.introcs.StdDraw;

public class Game {
	private static final double PLAYER_SPEED = 0.01;
	private static final double BALL_RADIUS = 0.025;
	private static final double BALL_MIN_VELOCITY = 0.005;
	private static final double BALL_MAX_VELOCITY = 0.01;
	private static final int INITIAL_BALL_COUNT = 3;
	private Player player;
	private List<Ball> balls;
	private int score;
	private int highScore;
	private long scoreTimer;
	private long ballIncreaseTimer;

	public Game() {
		this.player = new Player(0.5, 0.5, BALL_RADIUS);
		this.balls = new ArrayList<>();
		this.score = 0;
		this.highScore = 0;

		resetBalls(INITIAL_BALL_COUNT);
		StdDraw.enableDoubleBuffering();

		this.scoreTimer = System.currentTimeMillis();
		this.ballIncreaseTimer = System.currentTimeMillis();
	}

	public void start() {
		while (true) {
			update();
			draw();
			StdDraw.pause(10);
		}
	}

	private void update() {
        handleInput();

        boolean collision = false;
        for (Ball ball : balls) {
            ball.move();
            ball.bounceIfNeeded();

            if (ball.collidesWith(player)) {
                collision = true;
            }
        }

        handleBallCollisions();
        if (collision) {
            resetGame();
        }

        long now = System.currentTimeMillis();
        if (now > scoreTimer + 1000) {
            score++;
            if (score > highScore) {
                highScore = score;
            }

            scoreTimer = now;
        }

        if (now > ballIncreaseTimer + 10000) {
            addBall();
            ballIncreaseTimer = now;
        }
    }

	private void handleInput() {
        if (StdDraw.isKeyPressed(KeyEvent.VK_W)) {
            player.move(0, PLAYER_SPEED);
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_S)) {
            player.move(0, -PLAYER_SPEED);
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_A)) {
            player.move(-PLAYER_SPEED, 0);
        }
        if (StdDraw.isKeyPressed(KeyEvent.VK_D)) {
            player.move(PLAYER_SPEED, 0);
        }
        player.clampPosition(0, 1, 0, 1);
    }

	private void handleBallCollisions() {
        for (int i = 0; i < balls.size(); i++) {
            for (int j = i + 1; j < balls.size(); j++) {
                if (balls.get(i).collidesWith(balls.get(j))) {
                    balls.get(i).reverseVelocity();
                    balls.get(j).reverseVelocity();
                }
            }
        }
    }

    private void resetGame() {
        resetBalls(INITIAL_BALL_COUNT);
        player.setPosition(0.5, 0.5);
        score = 0;
        scoreTimer = System.currentTimeMillis();
    	ballIncreaseTimer = System.currentTimeMillis();
    }

    private void resetBalls(int count) {
        balls.clear();
        for (int i = 0; i < count; i++) {
            balls.add(Ball.randomBall(BALL_RADIUS, BALL_MIN_VELOCITY, BALL_MAX_VELOCITY));
        }
    }

    private void addBall() {
        balls.add(Ball.randomBall(BALL_RADIUS, BALL_MIN_VELOCITY, BALL_MAX_VELOCITY));
    }

    private void draw() {
        StdDraw.clear();
        StdDraw.setPenColor(Color.RED);
        for (Ball ball : balls) {
            ball.draw();
        }

        StdDraw.setPenColor(Color.BLACK);
        player.draw();
        StdDraw.text(0.5, 0.1, "Score: " + score + " High Score: " + highScore);
        StdDraw.show();
    }

	public static void main(String[] args) {
		new Game().start();
	}
}