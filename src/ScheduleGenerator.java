import java.time.LocalDate;
import java.util.ArrayList;

public class ScheduleGenerator {
    private final PriorityCalculator calculator = new PriorityCalculator();
    // Returns one number per topic: how many hours to study it on this day.
    // Each topic gets a share of dailyHours equal to its share of the total score.
    public double[] hoursForDay(ArrayList<Topic> topics, int dailyHours, LocalDate day) {
        double[] hours = new double[topics.size()];
        double totalScore = 0;
        for (Topic topic : topics) {
            if (examStillAhead(topic, day)) {
                totalScore += calculator.score(topic, day);
            }
        }
        // Every exam is over, so there's nothing to divide
        if (totalScore == 0) {
            return hours;
        }
        for (int i = 0; i < topics.size(); i++) {
            Topic topic = topics.get(i);
            if (examStillAhead(topic, day)) {
                double share = calculator.score(topic, day) / totalScore;
                // Rounded to the nearest quarter hour so the plan is easy to read.
                hours[i] = Math.round(dailyHours * share * 4) / 4.0;
            }
        }
        return hours;
    }
    private boolean examStillAhead(Topic topic, LocalDate day) {
        return !topic.getExamDate().isBefore(day);
    }
}