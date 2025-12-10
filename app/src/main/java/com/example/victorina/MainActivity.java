package com.example.victorina;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;

public class MainActivity extends AppCompatActivity {

    private String selectedTopic = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        final LinearLayout ezzi = findViewById(R.id.ezzi);
        final LinearLayout hard = findViewById(R.id.hard);
        final LinearLayout unreal = findViewById(R.id.unreal);
        final Button startQizzBtn = findViewById(R.id.startQizzBtn);
        final TextView mainText = findViewById(R.id.main_text);
        final LinearLayout line1 = findViewById(R.id.line_1);
        final LinearLayout line2 = findViewById(R.id.line_2);

        ezzi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedTopic = "ezzi";
                ezzi.setBackgroundResource(R.drawable.round_back_white_stroke10);
                hard.setBackgroundResource(R.drawable.round_back_white10);
                unreal.setBackgroundResource(R.drawable.round_back_white10);
            }
        });

        hard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedTopic = "hard";
                hard.setBackgroundResource(R.drawable.round_back_white_stroke10);
                ezzi.setBackgroundResource(R.drawable.round_back_white10);
                unreal.setBackgroundResource(R.drawable.round_back_white10);
            }
        });

        unreal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedTopic = "unreal";
                unreal.setBackgroundResource(R.drawable.round_back_white_stroke10);
                hard.setBackgroundResource(R.drawable.round_back_white10);
                ezzi.setBackgroundResource(R.drawable.round_back_white10);
            }
        });

        startQizzBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedTopic.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Выберите викторину", Toast.LENGTH_SHORT).show();
                } else {
                    // Скрываем элементы при переходе к фрагменту
                    mainText.setVisibility(View.GONE);
                    line1.setVisibility(View.GONE);
                    line2.setVisibility(View.GONE);
                    startQizzBtn.setVisibility(View.GONE);

                    // Загружаем фрагмент викторины
                    QuizFragment quizFragment = new QuizFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("selectedTopic", selectedTopic);
                    quizFragment.setArguments(bundle);
                    getSupportFragmentManager().beginTransaction()
                            .replace(R.id.fragment_container, quizFragment)
                            .addToBackStack(null)
                            .commit();
                }
            }
        });

        // Восстановление элементов при возврате назад
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() {
            @Override
            public void onBackStackChanged() {
                if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
                    mainText.setVisibility(View.VISIBLE);
                    line1.setVisibility(View.VISIBLE);
                    line2.setVisibility(View.VISIBLE);
                    startQizzBtn.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}
