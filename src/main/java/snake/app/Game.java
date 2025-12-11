package snake.app;

import java.io.IOException;

public class Game {

    private static final int SCREEN_HEIGHT = 20;
    private static final int SCREEN_WIDTH  = 40;
    private static final int TICK_DELAY_MS = 120;

    private Snake snake;
    private Food food;
    private Direction direction;
    private int score = 0;

    public Game() {
        snake = new Snake(new Position(10, 10));
        food = new Food(SCREEN_HEIGHT, SCREEN_WIDTH);
        direction = Direction.RIGHT;
    }

    public void start() throws Exception {
        if (System.console() == null) {
            System.err.println("Attention: exécutez ce programme dans un vrai terminal (integrated/external).");
            return;
        }

        Renderer renderer = new Renderer();
        enableRawMode();
        try {
            while (true) {
                handleInput();
                update();
                renderer.render(snake, food, score, SCREEN_HEIGHT, SCREEN_WIDTH);
                Thread.sleep(TICK_DELAY_MS);
            }
        } finally {
            disableRawMode();
        }
    }

    private void enableRawMode() throws IOException, InterruptedException {
        Runtime.getRuntime().exec(new String[] { "sh", "-c", "stty -echo -icanon min 1 time 0" }).waitFor();
    }

    private void disableRawMode() throws IOException, InterruptedException {
        Runtime.getRuntime().exec(new String[] { "sh", "-c", "stty sane" }).waitFor();
    }

    private void handleInput() throws IOException {
        if (System.in.available() == 0) return;

        char c = (char) System.in.read();
        Direction newDir = switch (c) {
            case 'a' -> Direction.LEFT;
            case 'd' -> Direction.RIGHT;
            case 'w' -> Direction.UP;
            case 's' -> Direction.DOWN;
            default -> null;
        };

        if (newDir != null && !newDir.isOpposite(direction)) {
            direction = newDir;
        }
    }

    private void update() {
        Position next = snake.head().move(direction);

        if (next.row <= 0 || next.row >= SCREEN_HEIGHT - 1 ||
            next.col <= 0 || next.col >= SCREEN_WIDTH - 1 ||
            snake.occupies(next)) {
            gameOver();
        }

        if (next.equals(food.get())) {
            snake.grow(next);
            score++;
            food.respawn();
        } else {
            snake.move(next);
        }
    }

    private void gameOver() {
        System.out.println("GAME OVER - SCORE = " + score);
        System.exit(0);
    }

    public static void main(String[] args) throws Exception {
        new Game().start();
    }
}