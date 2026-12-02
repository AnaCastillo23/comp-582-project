// Purpose: Create a simple Java program that returns and displays a Hello World greeting.

// Task: Implement the getMessage() function to return the expected greeting.

// Unit Tests

// testHelloWorldMessage() – Verifies that the returned message is exactly "Hello, World!".

// testMessageIsNotEmpty() – Ensures the greeting is not empty.

// testMessageIsConsistent() – Checks that repeated calls return the same message.

// Expected Result

// All three JUnit tests should pass, confirming that the program returns the correct greeting consistently.

public class HelloWorld {

    // Returns a simple greeting message.
    public String getMessage() {
        return "Hello, World!";
    }

    public static void main(String[] args) {
        HelloWorld hello = new HelloWorld();
        System.out.println(hello.getMessage());
    }
}