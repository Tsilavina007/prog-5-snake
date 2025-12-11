# Snake Game

## Overview
This is a simple console-based Snake game implemented in Java. The player controls a snake that moves around the screen, eating food to grow longer while avoiding collisions with the walls and itself.

## Project Structure
```
snake
├── src
│   └── main
│       └── java
│           └── snake
│               ├── app
│               │   └── Game.java        # Main game logic
│               ├── model
│               │   ├── Snake.java       # Snake representation and behavior
│               │   ├── Food.java        # Food representation and respawning
│               │   ├── Position.java     # Position on the game grid
│               │   └── Direction.java    # Possible movement directions
│               └── ui
│                   └── Renderer.java     # Console rendering of the game
├── build.gradle                            # Gradle build configuration
├── .gitignore                              # Files to ignore in version control
└── README.md                               # Project documentation
```

## Setup Instructions
1. Ensure you have Java Development Kit (JDK) installed on your machine.
2. Clone the repository or download the project files.
3. Navigate to the project directory.
4. Build the project using Gradle:
   ```
   ./gradlew build
   ```
5. Run the game:
   ```
   java -cp build/libs/snake.jar snake.app.Game
   ```

## Gameplay
- Use the `W`, `A`, `S`, `D` keys to control the direction of the snake (if not work, click enter after your keys):
  - `W` - Up
  - `A` - Left
  - `S` - Down
  - `D` - Right
- The objective is to eat the food that appears on the screen to grow the snake.
- Avoid colliding with the walls or the snake's own body.
- The game ends when the snake collides with itself or the walls.
