# TDD Results – Answer Randomizer

## 1. User Story

**As an exam proctor,** I want the system to randomize the order of multiple-choice answer options for each test-taker so that students cannot share answers based on answer positions.

## 2. Task

**Task: Implement the `randomizeAnswers()` function.**

The function receives a list of multiple-choice answers and returns a shuffled copy of that list. It must preserve every answer, including duplicate choices, without modifying the original list. It must also handle invalid input, such as null lists or lists containing fewer than two answers.

## 3. Unit Tests

The `AnswerRandomizerTest.java` file contains four test methods:

| Test method                                 | Purpose                                                                      |
| ------------------------------------------- | ---------------------------------------------------------------------------- |
| `preservesEveryAnswerIncludingDuplicates()` | Verifies that all answers are preserved, including duplicates.               |
| `doesNotModifyOriginalAnswers()`            | Ensures the original list remains unchanged and a separate list is returned. |
| `rejectsNullAnswers()`                      | Checks that null input throws an `IllegalArgumentException`.                 |
| `rejectsFewerThanTwoAnswers()`              | Checks that empty lists and lists containing only one answer are rejected.   |

A helper method, `answerCounts()`, compares the number of occurrences of each answer to ensure duplicates are preserved.

## 4. Red-Green-Refactor Process

### Stage 1: RED – Writing the Tests

Four JUnit tests were created before implementing the answer-randomization functionality.

The `AnswerRandomizer.java` file currently contains a placeholder implementation:

```java
public List<String> randomizeAnswers(List<String> answers) {
    return null;
}
```

This placeholder allows the project to compile while the tests expose the missing functionality. The tests were executed using the Maven command mvn test.

**Actual Test Results:**

- Tests run: 4

- Failures: 2

- Errors: 1

- Skipped: 0

- Build result: BUILD FAILURE

**Observed issues:**

- The null-input test failed because the method did not throw the expected IllegalArgumentException.

- The answer-preservation test encountered a NullPointerException because the method returned null.

- The test output demonstrated that the required functionality and input validation were not yet implemented.

**Outcome:** The RED stage successfully demonstrated that the unit tests identify missing functionality in the initial implementation.

### Stage 2: GREEN – Implementing the Function

After identifying the problems in the RED stage, the randomizeAnswers() function was implemented using Java's Collections.shuffle() method.

The implementation includes:

- Input validation to reject null lists.
- Input validation to reject lists containing fewer than two answers.
- Creation of a copy of the original answer list.
- Shuffling of the copied list using Collections.shuffle().
- Returning the shuffled list without modifying the original.

The tests were executed again using mvn test.

**Actual result:**

- Tests run: 4
- Failures: 0
- Errors: 0
- Skipped: 0
- Build result: BUILD SUCCESS

**Outcome:** All four unit tests passed. The implementation successfully addressed the issues identified during the RED stage.

### Stage 3: REFACTOR – Reviewing and Improving the Code

After successfully passing all four unit tests, the implementation was reviewed to improve code readability and documentation.

The following improvements were made:

- Added JavaDoc documentation describing the method, its parameters, return value, and exception handling.
- Renamed the randomized variable to shuffledAnswers to make its purpose clearer.
- Kept the existing input validation and shuffling functionality unchanged.

The tests were executed again using mvn test to verify that the improvements did not affect the program's behavior.

**Actual result:**

- Tests run: 4
- Failures: 0
- Errors: 0
- Skipped: 0
- Build result: BUILD SUCCESS

## 5. Final Outcome

The goal of this task is to create a reusable answer-randomization function that preserves all answer choices, including duplicates, while protecting the original list and handling invalid input.

The completed implementation and its four JUnit tests will become part of the Automatic Quiz Generation project's unit-testing harness.

The refactoring improved code readability and documentation while preserving the original functionality. All four unit tests continued to pass.
