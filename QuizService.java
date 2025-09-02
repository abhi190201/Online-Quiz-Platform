package com.quiz.service;

import com.quiz.model.Quiz;
import com.quiz.util.FileUtil;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class QuizService {
    private final String QUIZ_DIR = "data/quizzes";

    public QuizService() {
        FileUtil.ensureDir(QUIZ_DIR);
    }

    public void saveQuiz(Quiz quiz) throws IOException {
        String path = QUIZ_DIR + File.separator + quiz.safeFileName();
        FileUtil.writeStringToFile(path, quiz.toFileContent());
    }

    public List<Quiz> listQuizzes() {
        List<Quiz> quizzes = new ArrayList<>();
        List<String> files = FileUtil.listFiles(QUIZ_DIR, ".quiz");
        for (String f : files) {
            try {
                String content = FileUtil.readStringFromFile(f);
                quizzes.add(Quiz.fromFileContent(content));
            } catch (Exception e) {
                System.err.println("Skipping invalid quiz file: " + f + " (" + e.getMessage() + ")");
            }
        }
        return quizzes;
    }
}
