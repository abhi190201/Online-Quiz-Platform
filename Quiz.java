package com.quiz.model;

import java.util.*;
import java.util.stream.Collectors;

public class Quiz {
    private String title;
    private List<Question> questions;

    public Quiz(String title, List<Question> questions) {
        this.title = title;
        this.questions = new ArrayList<>(questions);
    }

    public String getTitle() { return title; }
    public List<Question> getQuestions() { return Collections.unmodifiableList(questions); }

    // Serialize whole quiz
    // First line: QUIZ|<title>|<numQuestions>
    // Following lines: QUESTION lines
    public String toFileContent() {
        String safeTitle = title.replace("\n", " ");
        StringBuilder sb = new StringBuilder();
        sb.append("QUIZ|").append(safeTitle).append("|").append(questions.size()).append("\n");
        for (Question q : questions) {
            sb.append(q.toLine()).append("\n");
        }
        return sb.toString();
    }

    public static Quiz fromFileContent(String content) {
        String[] lines = content.split("\\R");
        if (lines.length == 0) throw new IllegalArgumentException("Empty quiz file");
        String[] header = lines[0].split("\\|", -1);
        if (header.length < 3 || !header[0].equals("QUIZ")) {
            throw new IllegalArgumentException("Invalid quiz header");
        }
        String title = header[1];
        int n = Integer.parseInt(header[2]);
        List<Question> qs = new ArrayList<>();
        for (int i = 1; i < lines.length; i++) {
            String line = lines[i].trim();
            if (line.isEmpty()) continue;
            qs.add(Question.fromLine(line));
        }
        if (qs.size() != n) {
            // Allow mismatch but warn
        }
        return new Quiz(title, qs);
    }

    public String safeFileName() {
        // make a safe filename from title
        String base = title.trim().toLowerCase()
                .replaceAll("[^a-z0-9\\- _]", "")
                .replaceAll("\\s+", "-");
        if (base.isEmpty()) base = "quiz";
        return base + ".quiz";
    }
}
