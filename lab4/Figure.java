package lab4;

/**
 * Abstract class Figure that implements IntFigure functions.
 *
 * @author Saul Garcia
 * @version 1.0
 * @since 2026-10-17
 */
public abstract class Figure implements IntFigure {
    /** Fields for setting the piece attributes (name, color, pos_x, pos_y) */
    private PieceType name;
    private Color color;
    private LocationX pos_X;
    private int pos_Y;

    /**Empty Constructor 
    sets all fields value to a default value
     */
    public Figure() {
        name = null;
        color = null;
        pos_X = null;
        pos_Y = 0;
    }

    /** Constructor sets all fields values to value passed by the parameters
    @param pieceName is the name of the Figure
    @param pieceColor is the color of the Figure (white or black)
    @param start_pos_X is the position of the Figure in the x-axis
    @param start_pos_Y is the position of the Figure in the y-axis
     */
    public Figure(PieceType pieceName, Color pieceColor, LocationX start_pos_X, int start_pos_Y) {
        this.name = pieceName;
        this.color = pieceColor;
        this.pos_X = start_pos_X;
        this.pos_Y = start_pos_Y;
    }

    /** Methods for Figure */

    /** method setColor set the new color of the Figure
     *  @param newColor holds the new color of the Figure
     */

    public void setColor(Color newColor) {
        this.color = newColor;
    }

    /** method setPos_X set the new x-position of the Figure
     *  @param newPosition holds the new x-position of the Figure
     */
    public void setPos_X(LocationX newPosition) {
        this.pos_X = newPosition;
    }

    /** method setPos_Y set the new y-position of the Figure
     *  @param newPosition holds the new y-position of the Figure
     */
    public void setPos_Y(int newPosition) {
        this.pos_Y = newPosition;
    }

    // GETTERS

    /** method getName returns Figure's name
     * @return name is the name of the Figure
     */
    public PieceType getName() {
        return name;
    }

    /** method getColor returns Figure's color
     * @return color is the color of the Figure
     */
    public Color getColor() {
        return color;
    }

    /** method getPos_X returns Figure's x-position
     * @return pos_X is the x-position of the Figure
     */
    public LocationX getPos_X() {
        return pos_X;
    }

    /** method getPos_Y returns Figure's y-position
     * @return pos_Y is the y-position of the Figure
     */
    public int getPos_Y() {
        return pos_Y;
    }
}
