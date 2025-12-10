package com.example.victorina;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;

public class QuizFragment extends Fragment {

    private EditText nameEditText;
    private Button startQuizButtonis;
    private TextView topicLevelView;
    private String selectedTopic = "";

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_quiz, container, false);

        // Инициализация элементов
        nameEditText = view.findViewById(R.id.nameEditText);
        startQuizButtonis = view.findViewById(R.id.startQuizButtonis);

        // Получаем выбранный уровень сложности
        Bundle args = getArguments();
        if (args != null) {
            selectedTopic = args.getString("selectedTopic", "");
        }

        topicLevelView = view.findViewById(R.id.topicLevelView);

        // Обработчик нажатия на кнопку
        startQuizButtonis.setOnClickListener(v -> {
            String name = nameEditText.getText().toString().trim();

            if (name.isEmpty()) {
                Toast.makeText(getActivity(), "Пожалуйста, введите ваше имя", Toast.LENGTH_SHORT).show();
            } else {
                // Переход к викторине с именем пользователя
                startQuiz(name);
            }
        });

        return view;
    }

    private void startQuiz(String name) {

        // Создаем новый фрагмент для вопросов викторины
        QuizQuestionFragment quizQuestionFragment = new QuizQuestionFragment();

        // Передача имени и выбранного уровня сложности в следующий фрагмент
        Bundle args = new Bundle();
        args.putString("userName", name);
        args.putString("selectedTopic", selectedTopic);
        quizQuestionFragment.setArguments(args);

        // Переход на новый фрагмент
        getFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, quizQuestionFragment)
                .addToBackStack(null)
                .commit();
    }
    
}


