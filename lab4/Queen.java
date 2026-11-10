package lab4;

/**
 * Class Queen that extends Rook and implements interface IntBishop.
 *
 * @author Saul Garcia
 * @version 1.0
 * @since 2026-10-17
 */
public class Queen extends Rook implements IntBishop {

    /** Constructor sets all fields values to value passed by the parameters
    @param pieceName is the name of the Figure
    @param pieceColor is the color of the Queen (white or black)
    @param start_pos_X is the position of the Queen in the x-axis
    @param start_pos_Y is the position of the Queen in the y-axis
     */
    public Queen(PieceType pieceName, Color pieceColor,
            LocationX start_pos_X, int start_pos_Y) {
        super(pieceName, pieceColor, start_pos_X, start_pos_Y);
    }

    /** method moveToBishop in Queen override the method from Intbishop
     * @return True or False if piece can move as a Bishop
     */
    @Override
    public boolean moveToBishop(LocationX targetX, int targetY) {

        try {
            ChessBoard board = new ChessBoard();

            if (!board.verifyCoordinate(targetX, targetY)) {
                throw new IllegalArgumentException("Invalid target position.");
            }

            int dx = Math.abs(targetX.ordinal() - getPos_X().ordinal());
            int dy = Math.abs(targetY - getPos_Y());

            return dx == dy && dx != 0;

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

   /** method moveTo use the Rook logic and the Bishop logic from iits interface, and applies them on a single function
     * @return True or False if piece can move as a Queen (using the Rook AND Bishop logic)
     */
    @Override
    public boolean moveTo(LocationX targetX, int targetY) {
        return super.moveTo(targetX, targetY)
                || moveToBishop(targetX, targetY);
    }

    /** method toString returns a formatted String to get the Queen info
     * @return string of the Queen info
     */
    @Override
    public String toString() {
        return "Color: " + getColor() + "\n"
                + "Position X: " + getPos_X() + "\n"
                + "Position Y: " + getPos_Y();
    }
}
