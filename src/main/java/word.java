package teagan_hawkins_project;

/* word.java is the class that manages guesses and the answer
Responsibilities:
    - Handles the guess validity and loads words from a text file to create an answer
*/

public class word {
    
    // Reads a text file into ArrayList<String>
    private String[] loadAnswers() {
        String[] answers = {"ozone", "guava", "earth", "grade", "guess", "goose", "route", "trade", "crank", "march", "octal", "hexed", "taiga", "blitz", "crypt"};
        return answers;
    }

    // Returns a random answer from the loadAnswers() array
    public String pickAnswer() {
        String[] answers = loadAnswers();
        int randomIndex = (int) (Math.random() * answers.length);
        return answers[randomIndex];
    }

    // Checks if the guess is valid, guess must be 5 lowercase letters
    public boolean guessValidity(String guess) {
        if (guess.length() != 5) {
            return false;
        }
        for (char c : guess.toCharArray()) {
            if (!Character.isLowerCase(c)) {
                return false;
            }
        }
        return true;
    }

}
