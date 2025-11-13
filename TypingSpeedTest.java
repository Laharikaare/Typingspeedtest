import java.util.Scanner;

public class TypingSpeedTest {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Welcome message
        System.out.println("===================================");
        System.out.println("        💻 TYPING SPEED TEST 💨     ");
        System.out.println("===================================");
        System.out.println("\nThis program will test how fast and accurately you can type.");
        System.out.println("First, you’ll enter a sentence of your choice.");
        System.out.println("Then, you’ll have to retype it as quickly and correctly as possible!\n");

        // Step 1: User gives custom sentence
        System.out.print("👉 Enter a sentence to use for the test: ");
        String sentence = sc.nextLine();

        // Wait before test begins
        System.out.println("\nPerfect! When you’re ready, press Enter to start the typing test...");
        sc.nextLine(); // Wait for Enter

        // Step 2: Start typing test
        System.out.println("\n🟢 Start typing the sentence now!");
        System.out.println("(When finished, press Enter.)");
        long startTime = System.currentTimeMillis(); // Start timer

        String typedSentence = sc.nextLine(); // User typing
        long endTime = System.currentTimeMillis();   // End timer

        // Step 3: Calculate time taken
        double timeTaken = (endTime - startTime) / 1000.0; // seconds

        // Step 4: Calculate words per minute (WPM)
        int wordCount = sentence.trim().split("\\s+").length;
        double wpm = (wordCount / timeTaken) * 60;

        // Step 5: Calculate accuracy
        int correctChars = 0;
        for (int i = 0; i < Math.min(sentence.length(), typedSentence.length()); i++) {
            if (sentence.charAt(i) == typedSentence.charAt(i)) {
                correctChars++;
            }
        }
        double accuracy = ((double) correctChars / sentence.length()) * 100;

        // Step 6: Display results neatly
        System.out.println("\n===================================");
        System.out.println("             RESULTS 📊            ");
        System.out.println("===================================");
        System.out.printf("⏱ Time Taken: %.2f seconds%n", timeTaken);
        System.out.printf("⚡ Typing Speed: %.2f words per minute (WPM)%n", wpm);
        System.out.printf("🎯 Accuracy: %.2f%%%n", accuracy);

        // Step 7: Friendly feedback message
        if (wpm >= 60) {
            System.out.println("\n🔥 Excellent! You type super fast!");
        } else if (wpm >= 30) {
            System.out.println("\n👍 Good job! You have decent speed.");
        } else {
            System.out.println("\n🙂 Keep practicing! You'll get faster.");
        }

        System.out.println("\nThank you for trying the Typing Speed Test!");
        System.out.println("===================================\n");

        sc.close();
    }
}
