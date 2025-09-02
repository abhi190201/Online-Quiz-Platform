package com.quiz.ui;

import com.quiz.model.Question;
import com.quiz.model.Quiz;
import com.quiz.model.Result;
import com.quiz.service.QuizService;
import com.quiz.service.ResultService;

import java.util.*;

public class ConsoleUI {
    private final Scanner scanner = new Scanner(System.in);
    private final QuizService quizService = new QuizService();
    private final ResultService resultService = new ResultService();

    public void start() {
        while (true) {
            System.out.println("\n=== Online Quiz Platform ===");
            System.out.println("1) Instructor");
            System.out.println("2) Student");
            System.out.println("0) Exit");
            System.out.print("Choose role: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    instructorMenu();
                    break;
                case "2":
                    studentMenu();
                    break;
                case "0":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void instructorMenu() {
        while (true) {
            System.out.println("\n--- Instructor Menu ---");
            System.out.println("1) Create a new quiz");
            System.out.println("2) List quizzes");
            System.out.println("0) Back");
            System.out.print("Select: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createQuizFlow();
                    break;
                case "2":
                    listQuizzes();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void studentMenu() {
        System.out.print("\nEnter your name: ");
        String studentName = scanner.nextLine().trim();
        if (studentName.isEmpty()) studentName = "Student";

        List<Quiz> quizzes = quizService.listQuizzes();
        if (quizzes.isEmpty()) {
            System.out.println("No quizzes available. Ask an instructor to create one.");
            return;
        }

        System.out.println("\n--- Available Quizzes ---");
        for (int i = 0; i < quizzes.size(); i++) {
            System.out.println((i + 1) + ") " + quizzes.get(i).getTitle());
        }
        System.out.print("Select quiz number (or 0 to cancel): ");
        int idx = readInt(0, quizzes.size());
        if (idx == 0) return;

        Quiz selected = quizzes.get(idx - 1);
        takeQuizFlow(selected, studentName);
    }

    private void createQuizFlow() {
        System.out.print("\nEnter quiz title: ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.");
            return;
        }

        System.out.print("How many questions? (1-100): ");
        int qCount = readInt(1, 100);

        List<Question> questions = new ArrayList<>();
        for (int i = 1; i <= qCount; i++) {
            System.out.println("\nQuestion " + i);
            System.out.print("Enter question text: ");
            String text = scanner.nextLine().trim();

            System.out.print("How many options? (2-6): ");
            int optCount = readInt(2, 6);
            List<String> options = new ArrayList<>();
            for (int j = 1; j <= optCount; j++) {
                System.out.print("Option " + j + ": ");
                String opt = scanner.nextLine().trim();
                options.add(opt);
            }

            System.out.print("Enter correct option number (1-" + optCount + "): ");
            int correct = readInt(1, optCount);

            questions.add(new Question(text, options, correct - 1));
        }

        Quiz quiz = new Quiz(title, questions);
        try {
            quizService.saveQuiz(quiz);
            System.out.println("\nQuiz saved successfully!");
        } catch (Exception e) {
            System.out.println("Failed to save quiz: " + e.getMessage());
        }
    }

    private void takeQuizFlow(Quiz quiz, String studentName) {
        System.out.println("\n=== Taking Quiz: " + quiz.getTitle() + " ===");
        int score = 0;
        int total = quiz.getQuestions().size();

        for (int i = 0; i < total; i++) {
            Question q = quiz.getQuestions().get(i);
            System.out.println("\nQ" + (i + 1) + ". " + q.getText());
            for (int j = 0; j < q.getOptions().size(); j++) {
                System.out.println("  " + (j + 1) + ") " + q.getOptions().get(j));
            }
            System.out.print("Your answer (1-" + q.getOptions().size() + "): ");
            int ans = readInt(1, q.getOptions().size()) - 1;

            if (ans == q.getCorrectIndex()) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Incorrect. Correct answer: " + (q.getCorrectIndex() + 1) + ") " + q.getOptions().get(q.getCorrectIndex()));
            }
        }

        System.out.println("\n--- Quiz Finished ---");
        System.out.println("Score: " + score + " / " + total);

        Result result = new Result(studentName, quiz.getTitle(), score, total);
        try {
            resultService.saveResult(result);
            System.out.println("Result saved.");
        } catch (Exception e) {
            System.out.println("Could not save result: " + e.getMessage());
        }
    }

    private void listQuizzes() {
        List<Quiz> quizzes = quizService.listQuizzes();
        if (quizzes.isEmpty()) {
            System.out.println("No quizzes available.");
            return;
        }
        System.out.println("\n--- Quizzes ---");
        for (Quiz q : quizzes) {
            System.out.println("• " + q.getTitle() + " (" + q.getQuestions().size() + " questions)");
        }
    }

    private int readInt(int min, int max) {
        while (true) {
            String s = scanner.nextLine().trim();
            try {
                int v = Integer.parseInt(s);
                if (v < min || v > max) {
                    System.out.print("Enter a number between " + min + " and " + max + ": ");
                } else {
                    return v;
                }
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid integer: ");
            }
        }
    }
}
