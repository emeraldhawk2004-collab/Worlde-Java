package teagan_hawkins_project;

/* UI.java
Responsibilities:
    - Displays the game interface
    - Prompts the player for input
    - Gives feedback based on the comparison results
*/
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import javax.swing.table.DefaultTableCellRenderer;

public class UI extends JFrame {

    private JFrame frame;
    private JTextField inputField;
    private JTextArea displayArea;
    private JButton submitButton;
    private JTable table;
    private JPanel panel;
    private String currentGuess;
    // color matrix to store background color for each cell (6 rows x 5 columns)
    private Color[][] cellColors = new Color[6][5];

    // constructor to set up the UI components
    public UI() {
        frame = new JFrame("Wordle");
        inputField = new JTextField(10);
        displayArea = new JTextArea(10, 30);
        submitButton = new JButton("Submit Guess");
        table = new JTable();
        currentGuess = "     ";

        // action listener for submit button, button takes contents inputField 
        submitButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                currentGuess = inputField.getText();

                inputField.setText("");
            }
        });

        // layout setup
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        // layout components in panel
        panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(table);
        panel.add(displayArea);
        panel.add(inputField);
        panel.add(submitButton);
        frame.add(panel);

        // component properties
        displayArea.setEditable(false);
        table.setEnabled(false);

        // set table model with 6 rows and 5 columns
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object[6][5],
            new Character[] {' ', ' ', ' ', ' ', ' '}
        ));

        // initialize cell color matrix to white
        for (int r = 0; r < cellColors.length; r++) {
            for (int c = 0; c < cellColors[r].length; c++) {
                cellColors[r][c] = Color.WHITE;
            }
        }

        // use a custom cell renderer that reads colors from cellColors
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                // bounds check in case of stray calls
                if (row >= 0 && row < cellColors.length && column >= 0 && column < cellColors[row].length) {
                    Color bg = cellColors[row][column];
                    setBackground(bg == null ? Color.WHITE : bg);
                } else {
                    setBackground(Color.WHITE);
                }
                setHorizontalAlignment(CENTER);
                return this;
            }
        });
    }

    // displays the state of the game with colors in the table for each cell
    void displayGame(String guess, int guessCount, char[] feedback) {
        for (int i = 0; i < 5; i++) {
            table.setValueAt(guess.charAt(i), guessCount, i);
            if (feedback[i] == 'G') {
                cellColors[guessCount][i] = Color.GREEN;
            } else if (feedback[i] == 'Y') {
                cellColors[guessCount][i] = Color.YELLOW;
            } else {
                cellColors[guessCount][i] = Color.RED;
            }
        }
        // request table repaint so the renderer picks up new colors
        table.repaint();
    }
    
    // prompts the player to enter a guess in the display area
    void promptGuess(int remainingGuesses) {
        displayArea.setText("Da Rules:" + "\n" + "1. Guess 5 letter words only"  + "\n" + "2. Lower case letters only (no upper case or special characters)"  + "\n" + "Guesses Remaining: " + remainingGuesses + "\n" + "vvv ENTER YOUR GUESS BELOW vvv"); // placeholder
    }

    // prints the win or loss status or any errors in the display area
    void printResults(boolean win, String answer) {
        if (win) {
            displayArea.setText("Congratulations! You've won!"); // placeholder
        } else {
            displayArea.setText("Sorry, you've lost. Better luck next time!" + "\n" + "The Correct Answer Was: " + answer); // placeholder
        }
    }

    // prints an error message for invalid guesses in display area
    void printError(String message) {
        displayArea.setText("Error: " + message);
    }

    // waits for submit button to activate and returns the player's guess from the UI input field
    public String takeGuess() {
        // wait for the submit button to be pressed
        while (currentGuess.equals("     ")) {
            try {
                Thread.sleep(100); // sleep briefly to avoid busy-waiting
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        String guess = currentGuess;
        currentGuess = "     "; // reset for next input
        return guess;
    }
}
