import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class CsvStorage {
    private static final String FILE_PATH = "data/topics.csv";
    // Each topic is one line: subject,name,examDate,confidence
    // Commas inside a field wouldn't work which is why the input prompts reject them.
    public static void saveTopics(ArrayList<Topic> topics) {
        new File("data").mkdirs();
        try {
            PrintWriter writer = new PrintWriter(FILE_PATH);
            for (Topic topic : topics) {
                writer.println(topic.getSubject() + "," + topic.getName() + ","
                        + topic.getExamDate() + "," + topic.getConfidence());
            }
            writer.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not save topics.");
        }
    }
    public static ArrayList<Topic> loadTopics() {
        ArrayList<Topic> topics = new ArrayList<>();
        File file = new File(FILE_PATH);
        // First run is no file yet so thats why we start with an empty list instead.
        if (!file.exists()) {
            return topics;
        }
        try {
            Scanner reader = new Scanner(file);
            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] parts = line.split(",");
                try {
                    topics.add(new Topic(parts[0], parts[1], LocalDate.parse(parts[2]),
                            Integer.parseInt(parts[3])));
                } catch (Exception e) {
                    // A line with too few fields, a bad date, or a bad number. Skip it so one damaged line doesn't stop the rest
                    System.out.println("Skipping bad line in topics.csv: " + line);
                }
            }
            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not read topics.");
        }
        return topics;
    }
}