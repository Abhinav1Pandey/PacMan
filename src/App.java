import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
        int rowCount = 21;           // Number of rows in the window
        int colCount = 19;           // Number of columns in the window
        int tileSize = 32;           // size of one tile in pixels

        int boardWidth = colCount * tileSize;               // width of the game board
        int boardHeight = rowCount * tileSize;              // height of the game board

        JFrame frame = new JFrame("Pac Man");            // the game window
        // frame.setVisible(true);                              // making the window visible;
        frame.setSize(boardWidth, boardHeight);                 // setting board size         
        frame.setLocationRelativeTo(null);                   // positioning the window to centre of screen
        frame.setResizable(false);                   // Setting frame resizability to false
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // enabling closing operation 
        
        PacMan pacmanGame = new PacMan();                       // Instance of PacMan class
        frame.add(pacmanGame);                                  // adding the pacman panel to the window
        frame.pack();                                           // making sure panel using the complete window
        frame.setVisible(true);                              // making the window visible;
    }
}
