package snake.ui;

import snake.model.Snake;
import snake.model.Food;

public class Renderer {

    public void render(Snake snake, Food food, int score, int screenHeight, int screenWidth) {
        clearConsole();
        drawBorders(screenHeight, screenWidth);
        drawSnake(snake);
        drawFood(food);
        drawScore(score);
    }

    private void clearConsole() {
        // Clear the console for a fresh render
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    private void drawBorders(int screenHeight, int screenWidth) {
        for (int row = 0; row < screenHeight; row++) {
            for (int col = 0; col < screenWidth; col++) {
                if (row == 0 || row == screenHeight - 1 || col == 0 || col == screenWidth - 1) {
                    System.out.print("#");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    private void drawSnake(Snake snake) {
        snake.getBody().forEach(position -> {
            System.out.print("\033[" + position.row + ";" + position.col + "H*");
        });
    }

    private void drawFood(Food food) {
        System.out.print("\033[" + food.get().row + ";" + food.get().col + "H@");
    }

    private void drawScore(int score) {
        System.out.print("\033[" + (screenHeight + 1) + ";0HScore: " + score);
    }
}