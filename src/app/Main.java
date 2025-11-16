package app;

import java.util.function.Function;
import java.util.function.Supplier;

public class Main {

    public static void main(String[] args) {

        System.out.println("1. Anonymous class (MathOperation)");
        MathOperation addition = new MathOperation() {

            @Override
            public int operate(int a, int b) {
                return a + b;
            }
        };

        int resultAdd = addition.operate(69, 2);
        System.out.println("Addition (69 + 2): " + resultAdd);

        System.out.println("\n2. Lambda(StringManipulator)");
        StringManipulator toUppercase = String::toUpperCase;

        String originalString = "people";
        String manipulatedString = toUppercase.manipulate(originalString);

        System.out.println("Original: " + originalString);

        System.out.println("Upper register: " + manipulatedString);

        System.out.println("\n3.Function (StringListProcessor)");

        Function<String, Integer> uppercaseCounter = StringListProcessor::countUppercase;
        String testString = "New Year ";
        int count = uppercaseCounter.apply(testString);

        System.out.println("Line: " + testString);

        System.out.println("Capital letters: " + count);

        System.out.println("\n4. Random (RandomNumberGenerator)");
        Supplier<Integer> randomNumberSupplier = () ->
                RandomNumberGenerator.generateRandomNumber(1, 100);

        int randomNumber = randomNumberSupplier.get();
        System.out.println("Random number (1-100): " + randomNumber);
    }
}
