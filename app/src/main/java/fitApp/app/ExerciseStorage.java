package fitApp.app;


import android.content.Context;
import android.content.SharedPreferences;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ExerciseStorage {

    private static final String PREFS_NAME = "exercise_prefs";
    private static final String KEY_EXERCISES = "exercise_list";

    public static void saveExercises(Context context, List<Exercise> exercises) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        Gson gson = new Gson();
        String json = gson.toJson(exercises);

        editor.putString(KEY_EXERCISES, json);
        editor.apply();
    }

    public static List<Exercise> loadExercises(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        String json = prefs.getString(KEY_EXERCISES, null);

        if (json == null) return new ArrayList<>();

        Gson gson = new Gson();
        Type type = new TypeToken<ArrayList<Exercise>>() {}.getType();
        return gson.fromJson(json, type);
    }
}
