
/**
 * Returns a shuffled copy of the provided answer choices.
 *
 * @param answers the original answer choices
 * @return a new list containing the shuffled answers
 * @throws IllegalArgumentException if the list is null
 * or contains fewer than two answers
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AnswerRandomizer {

    public List<String> randomizeAnswers(List<String> answers) {

        if (answers == null || answers.size() < 2) {
            throw new IllegalArgumentException(
                    "At least two answer choices are required.");
        }

        List<String> shuffledAnswers = new ArrayList<>(answers);
        Collections.shuffle(shuffledAnswers);

        return shuffledAnswers;
    }
}