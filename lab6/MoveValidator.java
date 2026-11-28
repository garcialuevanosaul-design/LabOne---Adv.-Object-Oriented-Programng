package lab6;

public class MoveValidator {
    public boolean checkMove(IntFigure activePiece, LocationX targetX, int targetY) {
        return activePiece.moveTo(targetX, targetY);
    }
}
