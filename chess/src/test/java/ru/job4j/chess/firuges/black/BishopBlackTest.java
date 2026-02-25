package ru.job4j.chess.firuges.black;


import org.junit.jupiter.api.Test;
import ru.job4j.chess.ImpossibleMoveException;
import ru.job4j.chess.firuges.Cell;
import ru.job4j.chess.firuges.Figure;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BishopBlackTest {

    @Test
    void whenFigureCreatedThenPositionIsSame() {
        Cell expectedCell = Cell.A4;
        Figure bishopBlack = new BishopBlack(expectedCell);
        assertThat(bishopBlack.position()).isEqualTo(expectedCell);
    }

    @Test
    void whenCopyThenPositionIsSame() {
        Cell expectedCell = Cell.A3;
        Figure bishopBlack = new BishopBlack(Cell.B5);
        Figure copied = bishopBlack.copy(expectedCell);
        assertThat(copied.position()).isEqualTo(expectedCell);
    }

    @Test
    void whenMoveThenPositionIsChanged() {
        Cell[] expectedWay = new Cell[] {Cell.D2, Cell.E3, Cell.F4, Cell.G5};
        Figure bishop = new BishopBlack(Cell.C1);
        Cell[] way = bishop.way(Cell.G5);
        assertThat(way).isEqualTo(expectedWay);
    }

    @Test
    void whenMoveNotDiagonalThenThrowsException() {
        Figure bishop = new BishopBlack(Cell.C1);
        assertThrows(ImpossibleMoveException.class, () -> bishop.way(Cell.C2));
    }

    @Test
    void whenIsDiagonalShouldReturnTrue() {
        BishopBlack bishop = new BishopBlack(Cell.A1);
        assertThat(bishop.isDiagonal(Cell.A1, Cell.C3)).isTrue();
        assertThat(bishop.isDiagonal(Cell.A3, Cell.B2)).isTrue();
    }

    @Test
    void whenNotIsDiagonalShouldThrowException() {
        BishopBlack bishop = new BishopBlack(Cell.A1);
        assertThat(bishop.isDiagonal(Cell.A1, Cell.A3)).isFalse();
    }
}