package com.example.victorina;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.google.android.material.button.MaterialButton;

import java.util.List;

public class QuizQuestionFragment extends Fragment {

    private TextView topicTextView;
    private TextView questionTextView;
    private MaterialButton answerButton1, answerButton2, answerButton3, answerButton4, homeButton, hintButton;

    private String userName;
    private String selectedTopic;

    private List<QuizQuestion> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;

    private CountDownTimer countDownTimer;
    private TextView timerTextView; // Для отображения времени
    private static final long TIME_LIMIT_MS = 30000; // 30 секунд на ответ
    private Vibrator vibrator;
    private MediaPlayer correctSound, wrongSound;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        Bundle args = getArguments();
        if (args != null) {
            userName = args.getString("userName");
            selectedTopic = args.getString("selectedTopic");
        }

        questions = QuizLoader.loadQuestions(requireContext(), selectedTopic);
        vibrator = (Vibrator) requireContext().getSystemService(requireContext().VIBRATOR_SERVICE);
        correctSound = MediaPlayer.create(requireContext(), R.raw.correct_sound);
        wrongSound = MediaPlayer.create(requireContext(), R.raw.wrong_sound);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_quiz_question, container, false);

        topicTextView = view.findViewById(R.id.topicTextView);
        questionTextView = view.findViewById(R.id.questionTextView);
        answerButton1 = view.findViewById(R.id.answerButton1);
        answerButton2 = view.findViewById(R.id.answerButton2);
        answerButton3 = view.findViewById(R.id.answerButton3);
        answerButton4 = view.findViewById(R.id.answerButton4);
        hintButton = view.findViewById(R.id.hintButton);
        homeButton = view.findViewById(R.id.homeButton);
        timerTextView = view.findViewById(R.id.timerTextView);



        if (questions.isEmpty()) {
            questionTextView.setText("Вопросы для выбранной сложности не найдены!");
        } else {
            showQuestion();
        }

        homeButton.setVisibility(View.GONE);
        homeButton.setOnClickListener(view1 -> {
            Intent intent = new Intent(getActivity(), MainActivity.class);
            startActivity(intent);
        });

        return view;
    }

    private void showQuestion() {
        if (currentQuestionIndex < questions.size()) {
            QuizQuestion currentQuestion = questions.get(currentQuestionIndex);

            questionTextView.setText("Вопрос " + (currentQuestionIndex + 1) + ": " + currentQuestion.getQuestion());
            answerButton1.setText(currentQuestion.getOptions().get(0));
            answerButton2.setText(currentQuestion.getOptions().get(1));
            answerButton3.setText(currentQuestion.getOptions().get(2));
            answerButton4.setText(currentQuestion.getOptions().get(3));

            resetButtonColors();
            enableAnswerButtons(true);

            setAnswerButtonListeners(currentQuestion);
            startTimer();
        }
    }

    private void setAnswerButtonListeners(QuizQuestion question) {
        answerButton1.setOnClickListener(v -> checkAnswer(answerButton1, question));
        answerButton2.setOnClickListener(v -> checkAnswer(answerButton2, question));
        answerButton3.setOnClickListener(v -> checkAnswer(answerButton3, question));
        answerButton4.setOnClickListener(v -> checkAnswer(answerButton4, question));
        hintButton.setOnClickListener(v -> showHint());
    }

    private void checkAnswer(MaterialButton selectedButton, QuizQuestion question) {
        stopTimer();
        animateButton(selectedButton);
        String selectedAnswer = selectedButton.getText().toString();
        String correctAnswer = question.getCorrectAnswer();

        if (selectedAnswer.equals(correctAnswer)) {
            selectedButton.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.green));
            score++;
            correctSound.start();
            vibrator.vibrate(VibrationEffect.createOneShot(200, VibrationEffect.DEFAULT_AMPLITUDE));
        } else {
            selectedButton.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.red));
            highlightCorrectAnswer(correctAnswer);
            wrongSound.start();
            vibrator.vibrate(VibrationEffect.createOneShot(500, VibrationEffect.DEFAULT_AMPLITUDE));
        }

        enableAnswerButtons(false);

        new Handler().postDelayed(this::nextQuestion, 1000);
    }

    private void highlightCorrectAnswer(String correctAnswer) {
        if (answerButton1.getText().equals(correctAnswer)) {
            answerButton1.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.green));
        } else if (answerButton2.getText().equals(correctAnswer)) {
            answerButton2.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.green));
        } else if (answerButton3.getText().equals(correctAnswer)) {
            answerButton3.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.green));
        } else if (answerButton4.getText().equals(correctAnswer)) {
            answerButton4.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.green));
        }
    }

    private void nextQuestion() {
        currentQuestionIndex++;

        if (currentQuestionIndex < questions.size()) {
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        topicTextView.setText("Викторина завершена!");
        questionTextView.setText("Ваш результат: " + score + " из " + questions.size());
        hintButton.setVisibility(View.GONE);
        answerButton1.setVisibility(View.GONE);
        answerButton2.setVisibility(View.GONE);
        answerButton3.setVisibility(View.GONE);
        answerButton4.setVisibility(View.GONE);
        homeButton.setVisibility(View.VISIBLE);
        timerTextView.setVisibility(View.GONE);
    }

    private void resetButtonColors() {
        int defaultColor = ContextCompat.getColor(requireContext(), R.color.black);
        answerButton1.setBackgroundColor(defaultColor);
        answerButton2.setBackgroundColor(defaultColor);
        answerButton3.setBackgroundColor(defaultColor);
        answerButton4.setBackgroundColor(defaultColor);

        int defaultTextColor = getResources().getColor(R.color.white);
        answerButton1.setTextColor(defaultTextColor);
        answerButton2.setTextColor(defaultTextColor);
        answerButton3.setTextColor(defaultTextColor);
        answerButton4.setTextColor(defaultTextColor);
    }

    private void enableAnswerButtons(boolean isEnabled) {
        answerButton1.setEnabled(isEnabled);
        answerButton2.setEnabled(isEnabled);
        answerButton3.setEnabled(isEnabled);
        answerButton4.setEnabled(isEnabled);
    }

    private void showHint() {
        QuizQuestion currentQuestion = questions.get(currentQuestionIndex);
        String hint = currentQuestion.getHint();

        if (hint != null && !hint.isEmpty()) {
            Toast.makeText(getActivity(),hint, Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(getActivity(), "Подсказки нет для этого вопроса", Toast.LENGTH_SHORT).show();
        }
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(TIME_LIMIT_MS, 1000) {
            public void onTick(long millisUntilFinished) {
                timerTextView.setText("Время: " + millisUntilFinished / 1000 + " сек");
            }

            public void onFinish() {
                timerTextView.setText("Время вышло!");
                handleTimeout();
            }
        }.start();
    }

    private void stopTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    private void handleTimeout() {
        Toast.makeText(getActivity(), "Вы не успели ответить! 😔", Toast.LENGTH_SHORT).show();
        enableAnswerButtons(false);

        highlightCorrectAnswer(questions.get(currentQuestionIndex).getCorrectAnswer());

        new Handler().postDelayed(this::showResult, 2000);
    }


    private void animateButton(MaterialButton button) {
        button.animate().scaleX(1.1f).scaleY(1.1f).setDuration(150)
                .withEndAction(() -> button.animate().scaleX(1f).scaleY(1f).setDuration(150));
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        if (correctSound != null) correctSound.release();
        if (wrongSound != null) wrongSound.release();
    }



}


