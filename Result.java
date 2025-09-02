package com.quiz.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Result {
    private String studentName;
    private String quizTitle;
    private int score;
    private int total;
    private LocalDateTime takenAt;

    public Result(String studentName, String quizTitle, int score, int total) {
        this.studentName = studentName;
        this.quizTitle = quizTitle;
        this.score = score;
        this.total = total;
        this.takenAt = LocalDateTime.now();
    }

    public String toCsvHeader() {
        return "timestamp,student,quiz,score,total";
    }

    public String toCsvLine() {
        String ts = takenAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        // Simple CSV escaping by wrapping in quotes and replacing internal quotes
        String sName = studentName.replace("\"", "\"\"");
        String qTitle = quizTitle.replace("\"", "\"\"");
        return String.format("\"%s\",\"%s\",\"%s\",%d,%d", ts, sName, qTitle, score, total);
    }
}
