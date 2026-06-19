import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {

        // 1. Predicate: Takes an input and returns a boolean (Checks if a number is even)
        Predicate<Integer> isEven = number -> number % 2 == 0;

        // 2. Consumer: Takes an input, performs an action, and returns nothing (Prints the number)
        Consumer<Integer> printNumber = number -> System.out.println("Processed Number: " + number);

        // 3. Supplier: Takes no input but returns a value (Supplies a default message)
        Supplier<String> defaultMessage = () -> "Keep it simple, keep it functional!";

        // --- Putting them to work ---
        int myNumber = 40;

        // Testing the Predicate and Consumer together
        if (isEven.test(myNumber)) {
            printNumber.accept(myNumber);
        } else {
            System.out.println(myNumber + " is odd.");
        }

        // Testing the Supplier
        System.out.println("Message from Supplier: " + defaultMessage.get());
    }
}