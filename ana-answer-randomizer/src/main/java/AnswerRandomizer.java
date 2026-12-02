/*
 * This program randomizes the order of multiple-choice
 * answers for a quiz. It preserves all original answer
 * choices and returns them in a shuffled order.
 * Unit tests verify answer preservation and error handling.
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

        List<String> randomized = new ArrayList<>(answers);
        Collections.shuffle(randomized);

        return randomized;
    }
}