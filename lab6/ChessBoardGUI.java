package lab6;
import java.awt.*;
import java.util.HashSet;
import java.util.Set;
import javax.swing.*;
public class ChessBoardGUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> createAndShowGUI());
    }

    private static void createAndShowGUI(){
        int rows = 9;
        int cols = 9;
        // Keep the active piece available across button clicks.
        GameState gameState = new GameState();
        Set<String> colorsSet = new HashSet<>();
        MoveValidator moveValidator = new MoveValidator();
        String[] pieces = {"ROOK", "PAWN", "BISHOP", "KNIGHT", "QUEEN", "KING"};
        colorsSet.add("BLACK");
        colorsSet.add("WHITE");
        JFrame frame = new JFrame("ChessBoard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Build the labeled chessboard and its cell panels.
        JPanel boardContainerPanel = new JPanel(new GridLayout(rows, cols, 9, 9));
        JPanel[][] boardCellArray = new JPanel[rows][cols];

        boardContainerPanel.add(new JLabel());
        for (int col = 1; col < 9; col++) {
            JLabel columnLabel = new JLabel(String.valueOf((char) ('A' + col - 1)), SwingConstants.CENTER);
            boardContainerPanel.add(columnLabel);
        }

        for (int row = 1; row < rows; row++) {
            JLabel rowLabel = new JLabel(String.valueOf(row), SwingConstants.CENTER);
            boardContainerPanel.add(rowLabel);

            for (int col = 1; col < cols; col++) {
                JPanel boardCell = new JPanel(new GridBagLayout());
                boolean isWhite = (row + col) % 2 == 0;
                boardCell.setBackground(isWhite ? java.awt.Color.WHITE : java.awt.Color.BLACK);
                boardCellArray[row][col] = boardCell;
                boardContainerPanel.add(boardCell);
            }
        }

        JButton placePieceButton = new JButton("Place Piece");
        JButton makeMoveButton = new JButton("Make a Move");
        JButton endGameButton = new JButton("End Game");
        JPanel controlPanel = new JPanel();
        controlPanel.add(placePieceButton);
        controlPanel.add(makeMoveButton);
        controlPanel.add(endGameButton);

        frame.add(boardContainerPanel, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);

        // Validate and place a selected piece at its starting coordinates.
        placePieceButton.addActionListener(e -> {
            JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));

            JTextField startRowField = new JTextField(5);
            JTextField startColField = new JTextField(5);
            JTextField colorField = new JTextField(15);
            JComboBox<String> pieceSelector = new JComboBox<>(pieces);   
            
            formPanel.add(new JLabel("Start Row (1-8):"));
            formPanel.add(startRowField);

            formPanel.add(new JLabel("Start Col (A-H):"));
            formPanel.add(startColField);
            
            formPanel.add(new JLabel("Color:"));
            formPanel.add(colorField);

            formPanel.add(new JLabel("Piece:"));
            formPanel.add(pieceSelector);

            int result = JOptionPane.showConfirmDialog(
                frame,
                formPanel,
                "Place Piece",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );

            if (result == JOptionPane.OK_OPTION) {
                String startRowInput = startRowField.getText().trim();
                String startColInput = startColField.getText().trim().toUpperCase();
                String colorInput = colorField.getText().trim().toUpperCase();

                if (!startColInput.matches("^[A-H]$")
                        || !startRowInput.matches("^[1-8]$")
                        || !colorsSet.contains(colorInput)) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "Enter a start column A-H, start row 1-8, and color WHITE or BLACK.",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                String selectedPiece = (String) pieceSelector.getSelectedItem();
                PieceType piece = PieceType.valueOf(selectedPiece);
                if (gameState.usedPieces.contains(piece)) {
                    JOptionPane.showMessageDialog(
                        frame,
                        "This piece type has already been used.",
                        "Piece Already Used",
                        JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                if (gameState.activePiece != null) {
                    int choice = JOptionPane.showConfirmDialog(
                        frame,
                        "Placing a new piece will clear the current board. Continue?",
                        "Clear Board?",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE
                    );
                    if (choice != JOptionPane.YES_OPTION) {
                        return;
                    }
                    clearBoard(boardCellArray);
                    gameState.activePiece = null;
                }

                LocationX startX = LocationX.valueOf(startColInput);
                int startY = Integer.parseInt(startRowInput);
                Color color = Color.valueOf(colorInput);
                int boardCol = startX.ordinal() + 1;
                Figure newPiece = createPiece(piece, color, startX, startY);

                placeImage(
                    boardCellArray,
                    startY,
                    boardCol,
                    "lab6/images/" + piece.name().toLowerCase() + ".png"
                );
                gameState.activePiece = newPiece;
                gameState.usedPieces.add(piece);
            }
        });

        // Check a destination and move the active piece if the move is legal.
        makeMoveButton.addActionListener(e -> {
            if (gameState.activePiece == null) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Place a piece before making a move.",
                    "No Piece",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            JPanel formPanel = new JPanel(new GridLayout(0, 2, 10, 10));
            JTextField targetRowField = new JTextField(5);
            JTextField targetColField = new JTextField(5);

            formPanel.add(new JLabel("Target Row (1-8):"));
            formPanel.add(targetRowField);
            formPanel.add(new JLabel("Target Col (A-H):"));
            formPanel.add(targetColField);

            int result = JOptionPane.showConfirmDialog(
                frame,
                formPanel,
                "Make a Move",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
            );

            if (result != JOptionPane.OK_OPTION) {
                return;
            }

            String targetRowInput = targetRowField.getText().trim();
            String targetColInput = targetColField.getText().trim().toUpperCase();

            if (!targetColInput.matches("^[A-H]$")
                    || !targetRowInput.matches("^[1-8]$")) {
                JOptionPane.showMessageDialog(
                    frame,
                    "Enter a target column A-H and target row 1-8.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            LocationX targetX = LocationX.valueOf(targetColInput);
            int targetY = Integer.parseInt(targetRowInput);
            int targetCol = targetX.ordinal() + 1;
            int startY = gameState.activePiece.getPos_Y();
            int startCol = gameState.activePiece.getPos_X().ordinal() + 1;

            if (!moveValidator.checkMove(gameState.activePiece, targetX, targetY)) {
                JOptionPane.showMessageDialog(
                    frame,
                    "The selected piece cannot move to that square.",
                    "Invalid Move",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }

            PieceType piece = gameState.activePiece.getName();
            placeImage(
                boardCellArray,
                targetY,
                targetCol,
                "lab6/images/" + piece.name().toLowerCase() + ".png"
            );

            boardCellArray[startY][startCol].removeAll();
            boardCellArray[startY][startCol].revalidate();
            boardCellArray[startY][startCol].repaint();
            gameState.activePiece.setPos_X(targetX);
            gameState.activePiece.setPos_Y(targetY);

            JOptionPane.showMessageDialog(
                frame,
                piece + " moved to " + targetX + targetY + ".",
                "Valid Move",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        endGameButton.addActionListener(e -> frame.dispose());
        frame.setSize(800, 800);
        frame.setVisible(true);
    }

    // Construct the selected concrete piece type.
    private static Figure createPiece(PieceType piece, Color color, LocationX startX, int startY) {
        switch (piece) {
            case ROOK:
                return new Rook(piece, color, startX, startY);
            case PAWN:
                return new Pawn(piece, color, startX, startY);
            case BISHOP:
                return new Bishop(piece, color, startX, startY);
            case KNIGHT:
                return new Knight(piece, color, startX, startY);
            case QUEEN:
                return new Queen(piece, color, startX, startY);
            case KING:
                return new King(piece, color, startX, startY);
            default:
                throw new IllegalArgumentException("Unsupported piece type: " + piece);
        }
    }

    // Display a piece image inside the requested board cell. (NO ORIGINAL CODE, FIXED A DIRECTORY ISSUE FOR THE IMAGES)
    private static void placeImage(
            JPanel[][] boardCellArray, int row, int col, String imagePath) {
        boardCellArray[row][col].removeAll();

        java.net.URL imgURL = ChessBoardGUI.class.getClassLoader().getResource(imagePath);
        if (imgURL == null) {
            System.err.println("Image resource not found on classpath: " + imagePath);
        }
        ImageIcon icon = (imgURL != null) ? new ImageIcon(imgURL) : new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel pieceLabel = new JLabel(scaledIcon);
        boardCellArray[row][col].add(pieceLabel);
        boardCellArray[row][col].revalidate();
        boardCellArray[row][col].repaint();
    }

    // Remove all piece images from the board cells.
    private static void clearBoard(JPanel[][] boardCellArray) {
        for (int row = 1; row < 9; row++) {
            for (int col = 1; col < 9; col++) {
                boardCellArray[row][col].removeAll();
                boardCellArray[row][col].revalidate();
                boardCellArray[row][col].repaint();
            }
        }
    }

    private static class GameState {
        private Figure activePiece;
        private final Set<PieceType> usedPieces = new HashSet<>();
    }
}
