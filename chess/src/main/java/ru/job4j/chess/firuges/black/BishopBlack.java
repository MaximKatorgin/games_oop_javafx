package ru.job4j.chess.firuges.black;

import ru.job4j.chess.ImpossibleMoveException;
import ru.job4j.chess.firuges.Cell;
import ru.job4j.chess.firuges.Figure;

public class BishopBlack implements Figure {
    private final Cell position;

    public BishopBlack(final Cell ps) {
        position = ps;
    }

    @Override
    public Cell position() {
        return position;
    }

    @Override
    public Cell[] way(Cell dest) {
        if (!isDiagonal(this.position(), dest)) {
            throw new ImpossibleMoveException(
                    String.format("Could not way by diagonal from %s to %s", position, dest)
            );
        }
        int size = Math.abs(this.position.getX() - dest.getX());
        Cell[] steps = new Cell[size];
        int deltaX = dest.getX() > position.getX() ? 1 : -1;
        int deltaY = dest.getY() > position.getY() ? 1 : -1;
        for (int index = 0; index < size; index++) {
            Cell step = Cell.findBy(
                    position.getX() + (index + 1) * deltaX,
                    position.getY() + (index + 1) * deltaY
            );
            steps[index] = step;
        }
        return steps;

    }

    public boolean isDiagonal(Cell source, Cell dest) {
        return source.getX() + source.getY() == dest.getY() + dest.getX()
                || Math.abs(source.getX() - source.getY()) == Math.abs(dest.getX() - dest.getY());
    }

    @Override
    public Figure copy(Cell dest) {
        return new BishopBlack(dest);
    }
}
