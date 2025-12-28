package fitApp.app;

//import android.os.Bundle;
//import android.widget.ProgressBar;
//import android.widget.TextView;
//import androidx.appcompat.app.AppCompatActivity;
//
///**
// * Zeigt den täglichen Schrittfortschritt inklusive Distanz, Kalorien und Zeit an.
// */
//public class StepCounterActivity extends AppCompatActivity {
//
//    private TextView textViewSteps, textViewDistance, textViewCalories, textViewTime;
//    private ProgressBar progressBarSteps;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_step_counter);
//
//        textViewSteps = findViewById(R.id.textViewSteps);
//        textViewDistance = findViewById(R.id.textViewDistance);
//        textViewCalories = findViewById(R.id.textViewCalories);
//        textViewTime = findViewById(R.id.textViewTime);
//        progressBarSteps = findViewById(R.id.progressBarSteps);
//
//        // Platzhalterwerte (später dynamisch mit Sensoren oder Datenbank)
//        int steps = 2986;
//        int goal = 5000;
//        float distance = 1.86f; // in km
//        int calories = 362;
//        String time = "0h 49m";
//
//        // Anzeigen
//        textViewSteps.setText(steps + " / " + goal);
//        progressBarSteps.setMax(goal);
//        progressBarSteps.setProgress(steps);
//
//        textViewDistance.setText("Gelaufene Strecke: " + distance + " km");
//        textViewCalories.setText("Kalorienverbrauch: " + calories + " kcal");
//        textViewTime.setText("Laufzeit: " + time);
//    }
//}
