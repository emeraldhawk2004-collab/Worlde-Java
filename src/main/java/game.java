package teagan_hawkins_project;

/* game.java is the Controller Class 
Responsibilities: 
    - Manage the game flow
    - Checks for a win or loss
    - Takes player input
*/

public class game {

    private comparator comparator = new comparator();
    private word word = new word();
    private UI ui = new UI();
    private String currentGuess;

    // Main method to start the game
    public static void main(String[] args) {
        game gameInstance = new game();
        gameInstance.playGame();
    }

    // loops the process of the game
    void playGame() {

        // intialize variables
        int guessCount = 0;
        currentGuess = "     ";
        // load answer word
        String answer = word.pickAnswer();

        // loop until win or 6 guesses
        while (!winState(currentGuess, answer, guessCount) && guessCount < 6) {

            // prompt player for guess
            ui.promptGuess(6 - guessCount);

            // take guess
            currentGuess = ui.takeGuess();

            // check for guess validity
            while (!word.guessValidity(currentGuess)) {
                // prints error message
                ui.printError("Invalid guess. Please try again.");

                // take new guess
                currentGuess = ui.takeGuess();
            }

            // compare guess to answer
            char[] feedback = comparator.compare(currentGuess, answer);

            // display feedback
            ui.displayGame(currentGuess, guessCount, feedback);

            // check if winState = true, else incrememnt guessCount
            if (winState(currentGuess, answer, guessCount)) {
                break;
            } else {
                guessCount++;
            }
        }

        // printResults (win or loss)
        ui.printResults(winState(currentGuess, answer, guessCount), answer);
    }

    // checks for correct guess or if six guesses have been made
    private boolean winState(String currentGuess, String answer, int guessCount) {
        if (currentGuess.equals(answer)) {
            return true;
        } else {
            return false;
        }
    }
}
