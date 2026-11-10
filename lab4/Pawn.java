package lab4;

/**
 * Class Pawn extends abstract class Figure.
 *
 * @author Saul Garcia
 * @version 1.0
 * @since 2026-10-17
 */
public class Pawn extends Figure {

    /**Empty Constructor 
    sets all fields value to a default value uisng the super()
     */
    public Pawn() {
        super();
    }

    /** Constructor sets all fields values to value passed by the parameters
    @param pieceName is the name of the Figure
    @param pieceColor is the color of the Pawn (white or black)
    @param start_pos_X is the position of the Pawn in the x-axis
    @param start_pos_Y is the position of the Pawn in the y-axis
     */
    public Pawn(PieceType pieceName, Color pieceColor,
            LocationX start_pos_X, int start_pos_Y) {
        super(pieceName, pieceColor, start_pos_X, start_pos_Y);
    }

    /** method moveTo overrides the function from Figure and apply the Pawn logic
     * @return True or False if the Pawn can move
     */
    @Override
    public boolean moveTo(LocationX targetX, int targetY) {

        try {
            ChessBoard board = new ChessBoard();

            if (!board.verifyCoordinate(targetX, targetY)) {
                throw new IllegalArgumentException("Invalid target position.");
            }

            if (targetX != getPos_X()) {
                return false;
            }

            if (getColor() == Color.WHITE) {
                return targetY == getPos_Y() + 1;
            }

            if (getColor() == Color.BLACK) {
                return targetY == getPos_Y() - 1;
            }

            return false;

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /** method toString returns a formatted String to get the Pawn info
     * @return string of the Pawn info
     */
    @Override
    public String toString() {
        return "Color: " + getColor() + "\n"
                + "Position X: " + getPos_X() + "\n"
                + "Position Y: " + getPos_Y();
    }
}
