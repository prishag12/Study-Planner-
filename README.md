# Study-Planner

# Project Overview
A Java-based study planner designed to help students manage their study time more effectively. It creates personalized study schedules based on upcoming exams, confidence levels in different topics, and available study hours.

# Problem
Students often struggle to prioritize what to study, spending too much time reviewing familiar topics while neglecting areas where they need more practice. I aim to make studying more organized and efficient.

# How It Works
The program asks for your topics (subject, topic name, exam date, and a confidence rating from 1 to 5), then how many hours you can study per day and the most hours you want on any one topic. It scores each topic, splits each day's hours between topics by score, and prints a plan for the next 7 days. Topics are saved to a CSV file so you don't have to retype them next time. The score is weakness times urgency. Low confidence means high weakness, and a closer exam means higher urgency. A topic with a low confidence rating and a close exam gets the most time.

![System diagram](docs/system-diagram.png)

- `Main.java` handles the console input and prints the plan.
- `Topic.java` holds one topic and rejects a confidence outside 1-5.
- `PriorityCalculator.java` scores a topic.
- `ScheduleGenerator.java` splits each day's hours between topics.
- `CsvStorage.java` saves and loads topics in `data/topics.csv`.

# Tech Stack
- Language: Java
- Libraries: java.util, java.time, java.io
- Interface: console
- Data storage: a CSV file (`data/topics.csv`)
- Tools: VS Code and GitHub

# Setup
You need Java (JDK 11 or newer). Check with `java -version`.

```
git clone https://github.com/prishag12/Study-Planner-.git
cd Study-Planner-
javac -d out src/*.java
java -cp out Main
```
### Example
Input (what you type is after each colon):

```
=== Smart Study Planner ===
Subject (or 'done' to finish): Math
Topic name: Algebra
Exam date (yyyy-MM-dd): 2026-12-03
Confidence (1 = lost, 5 = mastered): 1
Subject (or 'done' to finish): History
Topic name: US
Exam date (yyyy-MM-dd): 2026-12-12
Confidence (1 = lost, 5 = mastered): 4
Subject (or 'done' to finish): done
Hours you can study each day (1-24): 6
Max hours on one topic per day (1-6): 3
```

Output (first two days):

```
=== Study Plan (next 7 days) ===
2026-11-29
  Math - Algebra: 3.00 hrs
  History - US: 1.00 hrs
2026-11-30
  Math - Algebra: 3.00 hrs
  History - US: 0.75 hrs
```
Math gets the most time because the exam is close and my confidence is low, and the 3 hour cap stops it from taking the whole day.

## Roadmap
- [x] Set up GitHub repository and project structure
- [x] Build the user input system
- [x] Add study availability input
- [x] Make the priority algorithm
- [x] Generate study schedules
- [x] Display the schedule in the console
- [x] Save and load topics with a CSV file
- [x] Schedule feature: max amount of hours per topic per day (built on its own branch)
- [ ] Save the generated schedule to a CSV file
- [ ] Track completed study sessions
- [ ] Google Calendar integration
- [ ] Reminders for upcoming exams

## Demo
Video walkthrough: https://youtu.be/yqyUsEVu3hU