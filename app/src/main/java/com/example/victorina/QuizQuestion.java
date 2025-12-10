package com.example.victorina;

import java.util.List;

public class QuizQuestion {
    private String question;
    private List<String> options;

    private String hint;
    private String correctAnswer;

    // Геттеры и сеттеры
    public String getQuestion() {
        return question;
    }

    public List<String> getOptions() {
        return options;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getHint() {
        return hint;
    }

}
