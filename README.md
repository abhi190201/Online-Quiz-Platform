# Online Quiz Platform (Java Console App)

A simple, **runnable** Java console application where instructors can create quizzes and students can take quizzes with **instant feedback**. Data is saved to files (no external libraries).

## Project Structure
```
quiz-platform/
  src/
    com/quiz/app/Main.java
    com/quiz/ui/ConsoleUI.java
    com/quiz/model/Question.java
    com/quiz/model/Quiz.java
    com/quiz/model/Result.java
    com/quiz/service/QuizService.java
    com/quiz/service/ResultService.java
    com/quiz/util/FileUtil.java
  data/
    quizzes/    # saved quizzes (*.quiz)
    results/    # saved results (results.csv)
```

## How to Compile & Run

Using terminal or command prompt:

```bash
# 1) Go to project folder
cd quiz-platform

# 2) Compile
javac -d out -sourcepath src src/com/quiz/app/Main.java

# 3) Run
java -cp out com.quiz.app.Main
```

Tested with Java 8+.

## Notes
- Avoid using the `|` character in question text or options (used as a delimiter in the file format).
- Quizzes save to `data/quizzes/` and results append to `data/results/results.csv`.
- During a quiz, students get instant feedback after **each** question and a final score summary is saved.
