package com.quiz.model;

import java.util.*;

public class Question {
    private String text;
    private List<String> options;
    private int correctIndex;

    public Question(String text, List<String> options, int correctIndex) {
        this.text = text;
        this.options = new ArrayList<>(options);
        this.correctIndex = correctIndex;
    }

    public String getText() { return text; }
    public List<String> getOptions() { return Collections.unmodifiableList(options); }
    public int getCorrectIndex() { return correctIndex; }

    // Serialize to a single line for file storage
    // Format: QUESTION|<text>|<opt1>~<opt2>~...|<correctIndex>
    public String toLine() {
        String safeText = text.replace("\n", " ");
        List<String> safeOpts = new ArrayList<>();
        for (String o : options) {
            safeOpts.add(o.replace("\n", " "));
        }
        return "QUESTION|" + safeText + "|" + String.join("~", safeOpts) + "|" + correctIndex;
    }

    public static Question fromLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 4 || !parts[0].equals("QUESTION")) {
            throw new IllegalArgumentException("Invalid question line: " + line);
        }
        String text = parts[1];
        List<String> options = new ArrayList<>(Arrays.asList(parts[2].split("~", -1)));
        int correctIndex = Integer.parseInt(parts[3]);
        return new Question(text, options, correctIndex);
    }
}
