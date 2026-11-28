import java.time.LocalDate;

public class Topic{
    private final String subject;
    private final String name;
    private final LocalDate examDate;
    private final int confidence;


    public Topic(String subject, String name, LocalDate examDate, int confidence) {
        if (confidence < 1 || confidence > 5){
            throw new IllegalArgumentException("Confidence must be 1-5");
    }
    this.subject = subject;
    this.name = name;
    this.examDate = examDate;
    this.confidence = confidence;
  }  

public String getSubject(){
  return subject;
}

public String getName(){
  return name;
}
public LocalDate getExamDate(){
  return examDate;
}
public int getConfidence(){
  return confidence;
}

  @Override 
        public String toString() {
          return subject + " - " + name + " (exam " + examDate + ", confidence " + confidence + ")";
    }
}