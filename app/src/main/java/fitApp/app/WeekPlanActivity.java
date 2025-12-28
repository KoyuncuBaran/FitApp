package fitApp.app;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/**
 * Zeigt die geplanten Aktivitäten der Woche an.
 * Bei keiner Aktivität wird eine Hinweismeldung angezeigt.
 */
public class WeekPlanActivity extends AppCompatActivity {

    private LinearLayout linearLayoutActivities;
    private TextView textViewEmpty;
    private Button buttonToEvaluation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_week_plan);

        linearLayoutActivities = findViewById(R.id.linearLayoutActivities);
        textViewEmpty = findViewById(R.id.textViewEmpty);
        buttonToEvaluation = findViewById(R.id.buttonToEvaluation);

        // Platzhalter-Daten (später aus SharedPreferences / Room laden)
        List<String> activities = getStoredActivities();


        if (activities.isEmpty()) {
            textViewEmpty.setVisibility(View.VISIBLE);
        } else {
            textViewEmpty.setVisibility(View.GONE);
            for (String activity : activities) {
                addActivityView(activity);
            }
        }

        buttonToEvaluation.setOnClickListener(v ->
                startActivity(new Intent(this, EvaluationActivity.class))
        );
    }

    /**
     * Fügt eine Aktivität als einfache View dynamisch hinzu.
     */
    private void addActivityView(String activityText) {
        View activityView = getLayoutInflater().inflate(android.R.layout.simple_list_item_1, null);
        TextView textView = activityView.findViewById(android.R.id.text1);
        textView.setText(activityText);
        linearLayoutActivities.addView(activityView);
    }

    /**
     * Platzhalter für geplante Aktivitäten.
     */
    private List<String> getStoredActivities() {
        List<String> list = new ArrayList<>();
        List<Exercise> exercises = ExerciseStorage.loadExercises(this);
        for (Exercise ex : exercises) {
            list.add(ex.name + " – " + ex.description);
        }
        return list;
    }

}
