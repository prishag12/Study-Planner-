import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    // Keeps asking until the person types something real. 
    // Commas are rejected because the CSV file we save later uses commas to separate.
    private static String promptText(Scanner in, String message) {
        while (true) {
            System.out.print(message);
            String text = in.nextLine().trim();
            if (text.isEmpty()) {
                System.out.println("This can't be empty.");
            } else if (text.contains(",")) {
                System.out.println("Please don't use commas.");
            } else {
                return text;
            }
        }
    }


    private static int promptInt(Scanner in, String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(in.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // not a number at all, so fall through to the message below
            }
            System.out.printf("Please enter a whole number from %d to %d.%n", min, max);
        }
    }

    private static LocalDate promptDate(Scanner in, String message) {
        while (true) {
            System.out.print(message);
            try {
                LocalDate date = LocalDate.parse(in.nextLine().trim());
                if (!date.isBefore(LocalDate.now())) {
                    return date;
                }
                System.out.println("That date has already passed.");
            } catch (DateTimeParseException e) {
                System.out.println("Use the format yyyy-MM-dd, like 2026-12-10.");
            }
        }
    }
   public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Topic> topics = new ArrayList<>();

        System.out.println("=== Smart Study Planner ===");
        while (true) {
            String subject = promptText(in, "Subject (or 'done' to finish): ");
            if (subject.equalsIgnoreCase("done")) {
                break;
            }
            String name = promptText(in, "Topic name: ");
            LocalDate examDate = promptDate(in, "Exam date (yyyy-MM-dd): ");
            int confidence = promptInt(in, "Confidence (1 = lost, 5 = mastered): ", 1, 5);
            topics.add(new Topic(subject, name, examDate, confidence));
        }

        if (topics.isEmpty()) {
            System.out.println("No topics entered. Nothing to plan.");
            return;
        }

        // Whole hours only so we can reuse promptInt instead of writing a duplicate method for decimals.
        int dailyHours = promptInt(in, "Hours you can study each day (1-24): ", 1, 24);

        System.out.println("You entered " + topics.size() + " topics:");
        for (Topic topic : topics) {
            System.out.println(topic);
        }
        System.out.println("Studying " + dailyHours + " hours per day.");
}
}