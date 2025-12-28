package fitApp.app;


import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

/**
 * Bewertet, ob der Benutzer seine wöchentlichen Ziele erreicht hat,
 * zeigt Vergleich, Bewertung und motivierendes Feedback.
 */
public class EvaluationActivity extends AppCompatActivity {

    private TextView textViewGoals, textViewAchieved, textViewExtras, textViewRating, textViewFeedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_evaluation);

        // UI-Elemente binden
        textViewGoals = findViewById(R.id.textViewGoals);
        textViewAchieved = findViewById(R.id.textViewAchieved);
        textViewExtras = findViewById(R.id.textViewExtras);
        textViewRating = findViewById(R.id.textViewRating);
        textViewFeedback = findViewById(R.id.textViewFeedback);

        // Lade geplante Übungen
        List<Exercise> planned = ExerciseStorage.loadExercises(this);

        if (planned.isEmpty()) {
            textViewGoals.setText("Keine Ziele gesetzt.");
            textViewAchieved.setText("");
            textViewExtras.setText("");
            textViewRating.setText("Bewertung: 0%");
            textViewFeedback.setText("Fang mit ein paar Übungen an – du schaffst das!");
            return;
        }

        // Ziele anzeigen
        StringBuilder goalsText = new StringBuilder("Ziele:\n");
        for (Exercise ex : planned) {
            goalsText.append("– ").append(ex.name).append(": ").append(ex.description).append("\n");
        }
        textViewGoals.setText(goalsText.toString().trim());

        // Durchgeführte Übungen auswerten
        int achievedCount = 0;
        StringBuilder achievedText = new StringBuilder("Erreicht:\n");

        for (Exercise ex : planned) {
            if (ex.isDone) {
                achievedText.append("✅").append(ex.name).append(" durchgeführt\n");
                achievedCount++;
            } else {
                achievedText.append("❌").append(ex.name).append(" nicht durchgeführt\n");
            }
        }
        textViewAchieved.setText(achievedText.toString().trim());

        // Bewertung berechnen
        int total = planned.size();
        int rating = (int) ((achievedCount / (float) total) * 100);
        textViewRating.setText("Bewertung: " + rating + "%");

        // Extra-Aktivität (später dynamisch laden)
        // textViewExtras.setText("Extra: 1x Spaziergang mit 5.000 Schritten");

        // Feedback je nach Leistung
        if (rating >= 90) {
            textViewFeedback.setText(" Spitzenleistung! Du bist ein echtes Vorbild – weiter so!");
        } else if (rating >= 70) {
            textViewFeedback.setText(" Sehr gut! Fast alles geschafft – bleib dran!");
        } else if (rating >= 50) {
            textViewFeedback.setText(" Solide Leistung! Versuche nächste Woche noch etwas mehr.");
        } else if (rating > 0) {
            textViewFeedback.setText(" Du hast angefangen – das ist wichtig! Nächste Woche wird stärker.");
        } else {
            textViewFeedback.setText(" Starte jetzt! Kleine Schritte führen zum Erfolg.");
        }
    }
}
