import java.awt.*;
import java.awt.event.*;
import java.util.HashSet;
import javax.swing.*;

public class PacMan  extends JPanel{
    private int rowCount = 21;                                    // Number of rows in the window
    private int colCount = 19;                                    // Number of columns in the window
    private int tileSize = 32;                                    // size of one tile in pixels

    private int boardWidth = colCount * tileSize;                 // width of the game board
    private int boardHeight = rowCount * tileSize;                // height of the game board

    PacMan(){
        setPreferredSize(new Dimension(boardWidth, boardHeight)); // setting size of the window
        setBackground(Color.BLACK);                               // setting background color of window
    }
}
