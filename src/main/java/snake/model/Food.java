package snake.model;

import java.util.Random;

public class Food {
    private Position position;
    private final int screenHeight;
    private final int screenWidth;
    private final Random random;

    public Food(int screenHeight, int screenWidth) {
        this.screenHeight = screenHeight;
        this.screenWidth = screenWidth;
        this.random = new Random();
        respawn();
    }

    public Position get() {
        return position;
    }

    public void respawn() {
        int row = random.nextInt(screenHeight - 2) + 1; // Avoid walls
        int col = random.nextInt(screenWidth - 2) + 1; // Avoid walls
        position = new Position(row, col);
    }
}