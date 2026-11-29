import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
public class PriorityCalculator {
       //Higher priority means you should study it sooner. Then the weakness is multiplied by urgency so a weak topic with a far away exam is less urgent than a weak topic with an exam tomorrow.

    public double score(Topic topic, LocalDate today) {
        long daysLeft = ChronoUnit.DAYS.between(today, topic.getExamDate());
        if (daysLeft < 1) {
            daysLeft = 1;
        }
        double weakness = 6 - topic.getConfidence();
        double urgency = 10.0 / daysLeft;
        return weakness * (1 + urgency);
    }
}