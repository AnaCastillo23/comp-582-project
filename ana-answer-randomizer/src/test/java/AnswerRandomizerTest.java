import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class AnswerRandomizerTest {

    private final AnswerRandomizer randomizer = new AnswerRandomizer();

    @Test
    void preservesEveryAnswerIncludingDuplicates() {
        List<String> answers = List.of("A", "B", "A", "D");

        List<String> result = randomizer.randomizeAnswers(answers);

        assertEquals(answerCounts(answers), answerCounts(result));
    }

    @Test
    void doesNotModifyOriginalAnswers() {
        List<String> answers = new ArrayList<>(List.of("A", "B", "C", "D"));
        List<String> originalAnswers = new ArrayList<>(answers);

        List<String> result = randomizer.randomizeAnswers(answers);

        assertEquals(originalAnswers, answers);
        assertNotSame(answers, result);
    }

    @Test
    void rejectsNullAnswers() {
        assertThrows(IllegalArgumentException.class,
                () -> randomizer.randomizeAnswers(null));
    }

    @Test
    void rejectsFewerThanTwoAnswers() {
        assertThrows(IllegalArgumentException.class,
                () -> randomizer.randomizeAnswers(List.of()));
        assertThrows(IllegalArgumentException.class,
                () -> randomizer.randomizeAnswers(List.of("A")));
    }

    private Map<String, Integer> answerCounts(List<String> answers) {
        Map<String, Integer> counts = new HashMap<>();
        for (String answer : answers) {
            counts.merge(answer, 1, Integer::sum);
        }
        return counts;
    }
}