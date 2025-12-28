package fitApp.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Hauptmenü der App mit Navigation zu den Hauptfunktionen.
 */
public class MainActivity extends AppCompatActivity {

    private TextView textViewGreeting;

    private String recommendation;

    private Button buttonPlan, buttonExercises, buttonProgress, buttonSteps, buttonInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        boolean isRegistered = prefs.getBoolean("is_registered", false);

        if (!isRegistered) {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_main);

        // Views referenzieren
        textViewGreeting = findViewById(R.id.textViewGreeting);
        buttonPlan = findViewById(R.id.buttonPlan);
        buttonExercises = findViewById(R.id.buttonExercises);
        buttonProgress = findViewById(R.id.buttonProgress);
        // buttonSteps = findViewById(R.id.buttonSteps); // deaktiviert
        buttonInfo = findViewById(R.id.buttonInfo);
        Button buttonLogout = findViewById(R.id.buttonLogout);

        // Benutzerdaten laden
        String name = prefs.getString("name", "zurück");
        float bmi = prefs.getFloat("bmi", 0f);
        String bmiFormatted = String.format("%.1f", bmi);

        // Begrüßung + BMI anzeigen
        textViewGreeting.setText(" Willkommen, " + name + "!\n Dein BMI: " + bmiFormatted);

        TextView textViewRecommendation = findViewById(R.id.textViewRecommendation);

        if (bmi < 18.5f) {
            recommendation = "Leichte Bewegung 3x pro Woche empfohlen";
        } else if (bmi < 25f) {
            recommendation = "Regelmäßige Bewegung 3–4x pro Woche empfohlen";
        } else if (bmi < 30f) {
            recommendation = "Mindestens 4x Bewegung pro Woche empfohlen!!!";
        } else {
            recommendation = "Tägliche Bewegung empfohlen";
        }

        textViewRecommendation.setText(recommendation);

        // Navigation
        buttonPlan.setOnClickListener(v -> startActivity(new Intent(this, WeekPlanActivity.class)));
        buttonExercises.setOnClickListener(v -> startActivity(new Intent(this, ExerciseActivity.class)));
        buttonProgress.setOnClickListener(v -> startActivity(new Intent(this, EvaluationActivity.class)));

        // Optional: Schrittzähler deaktiviert
        /*
        if (buttonSteps != null) {
            buttonSteps.setOnClickListener(v -> startActivity(new Intent(this, StepCounterActivity.class)));
        }
        */

        buttonInfo.setOnClickListener(v -> startActivity(new Intent(this, WhoInfoActivity.class)));

        // Abmelden
        buttonLogout.setOnClickListener(v -> {
            prefs.edit().clear().apply();

            Intent intent = new Intent(this, RegisterActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}