package lab4;

/**
 * Class Knight extends abstract class Figure.
 *
 * @author Saul Garcia
 * @version 1.0
 * @since 2026-10-17
 */
public class Knight extends Figure {

    /**Empty Constructor 
    sets all fields value to a default value uisng the super()
     */
    public Knight() {
        super();
    }

    /** Constructor sets all fields values to value passed by the parameters
    @param pieceName is the name of the Figure
    @param pieceColor is the color of the Knight (white or black)
    @param start_pos_X is the position of the Knight in the x-axis
    @param start_pos_Y is the position of the Knight in the y-axis
     */    public Knight(PieceType pieceName, Color pieceColor,
            LocationX start_pos_X, int start_pos_Y) {
        super(pieceName, pieceColor, start_pos_X, start_pos_Y);
    }

    /** method moveTo overrides the function from Figure and apply the Knight logic
     * @return True or False if the Knight can move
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

            return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /** method toString returns a formatted String to get the Knight info
     * @return string of the Knight info
     */
    @Override
    public String toString() {
        return "Color: " + getColor() + "\n"
                + "Position X: " + getPos_X() + "\n"
                + "Position Y: " + getPos_Y();
    }
}
