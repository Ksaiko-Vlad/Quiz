package com.example.victorina;

import android.content.Context;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class QuizLoader {
    public static List<QuizQuestion> loadQuestions(Context context, String difficulty) {
        int resourceId = getResourceIdForDifficulty(context, difficulty);

        if (resourceId == 0) {
            return new ArrayList<>();
        }

        try {
            InputStream inputStream = context.getResources().openRawResource(resourceId);
            BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
            Gson gson = new Gson();
            return gson.fromJson(reader, new TypeToken<ArrayList<QuizQuestion>>(){}.getType());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private static int getResourceIdForDifficulty(Context context, String difficulty) {
        switch (difficulty.toLowerCase()) {
            case "ezzi":
                return R.raw.questions_ezzi;
            case "hard":
                return R.raw.questions_hard;
            case "unreal":
                return R.raw.questions_unreal;
            default:
                return 0;
        }
    }
}
