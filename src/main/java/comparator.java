package teagan_hawkins_project;

/* comparator.java
Responsibilities:
    - Compares the guess to the answer and gives colored feedback (green, yellow, red)
*/

public class comparator {

    // compares the guess and the answer, returns an aray of chars to display (G = Green, Y = Yellow, R = Red)
    public char[] compare(String guess, String answer) {
        char[] feedback = new char[guess.length()];

        // initialize feedback to R (incorrect) and a used[] to track matched answer letters
        for (int i = 0; i < guess.length(); i++) {
            feedback[i] = 'R';
        }

        boolean[] used = new boolean[answer.length()];

        // mark Greens and mark those answer letters as used
        for (int i = 0; i < guess.length(); i++) {
            if (guess.charAt(i) == answer.charAt(i)) {
                feedback[i] = 'G'; // correct position
                used[i] = true; // this answer letter is consumed
            }
        }

        // mark Yellows for remaining guess letters if an unused matching answer letter exists
        for (int i = 0; i < guess.length(); i++) {
            if (feedback[i] == 'G') {
                continue; // already handled
            }
            for (int j = 0; j < answer.length(); j++) {
                if (!used[j] && guess.charAt(i) == answer.charAt(j)) {
                    feedback[i] = 'Y';
                    used[j] = true; // consume this answer letter
                    break;
                }
            }
            // if no match found, feedback[i] remains 'R'
        }

        return feedback;

    }

}
