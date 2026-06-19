import java.util.function.Function;

public class Main {

  @FunctionalInterface
  interface GreetingService {
    void sayMessage(String message);
  }

  public static void main(String[] args) {
    // --- Price Calculation Logic ---
    Function<Double, Double> calc = p -> (p * 0.90) * 1.18;
    System.out.println("Final Price: " + calc.apply(1000.0));

    // --- Greeting Implementation ---
    String msg = "Hello World";

    // Anonymous Class
    GreetingService gs1 = new GreetingService() {
      @Override
      public void sayMessage(String message) {
        System.out.println("Anonymous Class: " + message);
      }
    };

    // Lambda Expression
    GreetingService gs2 = message -> System.out.println("Lambda Expression: " + message);

    // Execute
    gs1.sayMessage(msg);
    gs2.sayMessage(msg);
  }
}