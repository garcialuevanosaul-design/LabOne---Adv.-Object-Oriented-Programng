package lab4;

/**
 * Class King extends the class Queen.
 *
 * @author Saul Garcia
 * @version 1.0
 * @since 2026-10-17
 */
public class King extends Queen {

    /** Constructor sets all fields values to value passed by the parameters
    @param pieceName is the name of the Figure
    @param pieceColor is the color of the King (white or black)
    @param start_pos_X is the position of the King in the x-axis
    @param start_pos_Y is the position of the King in the y-axis
     */
    public King(PieceType pieceName, Color pieceColor,
            LocationX start_pos_X, int start_pos_Y) {
        super(pieceName, pieceColor, start_pos_X, start_pos_Y);
    }

   /** method moveTo use the Queen logic from the function with the same name
     * @return True or False if piece can move as a King(Using the Queen logic, that uses the Rook and Bishop logic)
     */
    @Override
    public boolean moveTo(LocationX targetX, int targetY) {

        try {
            ChessBoard board = new ChessBoard();

            if (!board.verifyCoordinate(targetX, targetY)) {
                throw new IllegalArgumentException("Invalid target position.");
            }

            int dx = Math.abs(targetX.ordinal() - getPos_X().ordinal());
            int dy = Math.abs(targetY - getPos_Y());

            return dx <= 1 && dy <= 1 && (dx != 0 || dy != 0);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /** method toString returns a formatted String to get the King info
     * @return string of the King info
     */
    @Override
    public String toString() {
        return "Color: " + getColor() + "\n"
                + "Position X: " + getPos_X() + "\n"
                + "Position Y: " + getPos_Y();
    }
}
