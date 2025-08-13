package agechecker;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

// Custom Exception class
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class AGECHECK {

    private static final Logger logger = Logger.getLogger("AgeLogger");

    static {
        try {
            FileHandler fileHandler = new FileHandler("age_errors.log", true);
            fileHandler.setFormatter(new SimpleFormatter());
            logger.addHandler(fileHandler);
            logger.setUseParentHandlers(false);
        } catch (IOException e) {
            System.out.println("Failed to set up logger: " + e.getMessage());
        }
    }

    public static void checkAge(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Age must be 18 or above.");
        } else {
            System.out.println("✅ Access granted. Age: " + age);
            logger.info("Access granted for age: " + age);
        }
    }

    public static void main(String[] args) {
        int age = 16; // Change this to test

        try {
            checkAge(age);
        } catch (InvalidAgeException e) {
            logger.severe("InvalidAgeException: " + e.getMessage());
            System.out.println("❌ Exception handled and logged.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
