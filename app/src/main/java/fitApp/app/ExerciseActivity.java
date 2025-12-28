package fitApp.app;


import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

/**
 * Aktivität zur Anzeige und Verwaltung von geplanten Übungen.
 */
public class ExerciseActivity extends AppCompatActivity {

    private LinearLayout linearLayoutExerciseList;
    private Button buttonAddExercise;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise);

        linearLayoutExerciseList = findViewById(R.id.linearLayoutExerciseList);
        buttonAddExercise = findViewById(R.id.buttonAddExercise);

        List<Exercise> exerciseList = ExerciseStorage.loadExercises(this);
        if (exerciseList.isEmpty()) {
            exerciseList = getDummyExercises(); // Erste Initialisierung
            ExerciseStorage.saveExercises(this, exerciseList);
        }

        for (Exercise ex : exerciseList) {
            addExerciseView(ex);
        }

        buttonAddExercise.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddExerciseActivity.class);
            startActivityForResult(intent, 1001);
        });
    }

    /**
     * Fügt eine View für eine Übung dynamisch hinzu.
     */
    private void addExerciseView(Exercise exercise) {
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.VERTICAL);
        container.setPadding(0, 0, 0, 32);

        TextView nameView = new TextView(this);
        nameView.setText(exercise.name + " – " + exercise.description);
        nameView.setTextSize(16);

        TextView difficultyView = new TextView(this);
        difficultyView.setText("Intensität: " + exercise.level);
        difficultyView.setTextSize(14);

        LinearLayout buttonRow = new LinearLayout(this);
        buttonRow.setOrientation(LinearLayout.HORIZONTAL);

        Button btnEdit = new Button(this);
        btnEdit.setText("LÖSCHEN");
        btnEdit.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Übung löschen?")
                    .setMessage("Möchtest du \"" + exercise.name + "\" wirklich löschen?")
                    .setPositiveButton("Löschen", (dialog, which) -> removeExercise(exercise))
                    .setNegativeButton("Abbrechen", null)
                    .show();
        });

//        Button btnInfo = new Button(this);
//        btnInfo.setText("Informationen");
//        btnInfo.setOnClickListener(v -> {
//            Toast.makeText(this, "Info zu " + exercise.name, Toast.LENGTH_SHORT).show();
//        });
        Button btnDone = new Button(this);
        btnDone.setText(exercise.isDone ? "Erledigt ✓" : "Als erledigt markieren");
        btnDone.setOnClickListener(v -> {
            exercise.isDone = true;
            updateExerciseDone(exercise);
            recreate(); // Ansicht aktualisieren
        });


        buttonRow.addView(btnEdit);
        // buttonRow.addView(btnInfo);
        buttonRow.addView(btnDone);

        container.addView(nameView);
        container.addView(difficultyView);
        container.addView(buttonRow);
        linearLayoutExerciseList.addView(container);
    }

    private void removeExercise(Exercise exercise) {
        List<Exercise> list = ExerciseStorage.loadExercises(this);
        list.remove(exercise);
        ExerciseStorage.saveExercises(this, list);
        recreate(); // Ansicht aktualisieren
    }

    private void updateExerciseDone(Exercise exercise) {
        List<Exercise> list = ExerciseStorage.loadExercises(this);
        for (Exercise ex : list) {
            if (ex.equals(exercise)) {
                ex.isDone = true;
                break;
            }
        }
        ExerciseStorage.saveExercises(this, list);
    }

    /**
     * Platzhalter für Übungen.
     */
    private List<Exercise> getDummyExercises() {
        List<Exercise> list = new ArrayList<>();
        list.add(new Exercise("Joggen", "15 min – 1x pro Woche", "einfach"));
        list.add(new Exercise("Kniebeugen", "2x pro Woche: 3 Sets mit 15 Wdh.", "einfach"));
        list.add(new Exercise("Liegestütze", "2x pro Woche: 3 Sets mit 15 Wdh.", "mittel"));
        return list;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1001 && resultCode == RESULT_OK) {
            Exercise newEx = (Exercise) data.getSerializableExtra(AddExerciseActivity.EXTRA_NEW_EXERCISE);
            addExerciseView(newEx);

            // speichern
            List<Exercise> current = ExerciseStorage.loadExercises(this);
            current.add(newEx);
            ExerciseStorage.saveExercises(this, current);
        }
    }
}