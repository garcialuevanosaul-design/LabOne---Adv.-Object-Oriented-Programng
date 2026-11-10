package lab4;

/**
 * Class Bishop that implements the IntBishop {@code moveToBishop} function.
 *
 * @author Saul Garcia
 * @version 1.0
 * @since 2026-10-17
 */
public class Bishop implements IntBishop {
    /** Fields for setting the Bishop attributes (color, pos_x, pos_y) */
    private Color color;
    private LocationX pos_X;
    private int pos_Y;

    /**Empty Constructor 
    sets all fields value to a default value
     */
    public Bishop() {
        color = null;
        pos_X = null;
        pos_Y = 0;
    }

    /** Constructor sets all fields values to value passed by the parameters
    @param pieceColor is the color of the Figure (white or black)
    @param start_pos_X is the position of the Figure in the x-axis
    @param start_pos_Y is the position of the Figure in the y-axis
     */
    public Bishop(Color pieceColor, LocationX start_pos_X, int start_pos_Y) {
        this.color = pieceColor;
        this.pos_X = start_pos_X;
        this.pos_Y = start_pos_Y;
    }

    /** Methods for Bishop */

    /** method setColor set the new color of the Bishop
     *  @param newColor holds the new color of the Bishop
     */

    public void setColor(Color newColor) {
        this.color = newColor;
    }

    /** method setPos_X set the new x-position of the Bishop
     *  @param newPosition holds the new x-position of the Bishop
     */
    public void setPos_X(LocationX newPosition) {
        this.pos_X = newPosition;
    }

    /** method setPos_Y set the new y-position of the Bishop
     *  @param newPosition holds the new y-position of the Bishop
     */
    public void setPos_Y(int newPosition) {
        this.pos_Y = newPosition;
    }

    // GETTERS

    /** method getColor returns Bishop color
     * @return color is the color of the Bishop
     */
    public Color getColor() {
        return color;
    }

    /** method getPos_X returns Bishop x-position
     * @return pos_X is the x-position of the Bishop
     */
    public LocationX getPos_X() {
        return pos_X;
    }

    /** method getPos_Y returns Bishop y-position
     * @return pos_Y is the y-position of the Bishop
     */
    public int getPos_Y() {
        return pos_Y;
    }

    /** method moveToBishop returns if Bishop can move to the desire target
     * @return True or False if the Bishop can move
     */
    @Override
    public boolean moveToBishop(LocationX targetX, int targetY) {
        int dx = Math.abs(targetX.ordinal() - getPos_X().ordinal());
        int dy = Math.abs(targetY - getPos_Y());

        return dx == dy && dx != 0;
    }

    /** method toString returns a formatted String to get the Bishop info
     * @return string of the Bishop info
     */
    @Override
    public String toString() {
        return "Color: " + getColor() + "\n"
                + "Position X: " + getPos_X() + "\n"
                + "Position Y: " + getPos_Y();
    }
}
