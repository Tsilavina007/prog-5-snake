package snake.model;

import java.util.LinkedList;

public class Snake {
    private LinkedList<Position> body;
    private int growthSpurtsRemaining;

    public Snake(Position initialPosition) {
        body = new LinkedList<>();
        body.add(initialPosition);
        growthSpurtsRemaining = 0;
    }

    public Position head() {
        return body.getFirst();
    }

    public void move(Position newHead) {
        body.addFirst(newHead);
        if (growthSpurtsRemaining > 0) {
            growthSpurtsRemaining--;
        } else {
            body.removeLast();
        }
    }

    public void grow(Position newHead) {
        body.addFirst(newHead);
        growthSpurtsRemaining++;
    }

    public boolean occupies(Position position) {
        return body.contains(position);
    }
}
