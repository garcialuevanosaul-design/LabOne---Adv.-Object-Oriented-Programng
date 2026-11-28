package lab6;

public class Bishop extends Figure implements IntBishop {

    public Bishop() {
        super();
    }

    public Bishop(PieceType pieceName, Color pieceColor,
            LocationX start_pos_X, int start_pos_Y) {
        super(pieceName, pieceColor, start_pos_X, start_pos_Y);
    }

    @Override
    public boolean moveToBishop(LocationX targetX, int targetY) {
        int dx = Math.abs(targetX.ordinal() - getPos_X().ordinal());
        int dy = Math.abs(targetY - getPos_Y());

        return dx == dy && dx != 0;
    }

    @Override
    public boolean moveTo(LocationX targetX, int targetY) {
        return moveToBishop(targetX, targetY);
    }


    @Override
    public String toString() {
        return "Color: " + getColor() + "\n"
                + "Position X: " + getPos_X() + "\n"
                + "Position Y: " + getPos_Y();
    }
}
