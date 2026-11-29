import java.time.LocalDate;

public class PriorityCalculator {
    // Higher score means study this topic sooner. Weakness is multiplied by urgency so a weak topic with a far-away exam ranks below one with an exam tomorrow.
    public double score(Topic topic, LocalDate today) {
        long daysLeft = topic.getExamDate().toEpochDay() - today.toEpochDay();
        if (daysLeft < 1) {
            daysLeft = 1;
        }
        // Flip the rating so low confidence gives a big number (1 becomes 5, 5 becomes 1).
        double weakness = 6 - topic.getConfidence();
        // The 10 is a number I picked by testing sample topics.fo
        double urgency = 10.0 / daysLeft;
        return weakness * (1 + urgency);
    }
}