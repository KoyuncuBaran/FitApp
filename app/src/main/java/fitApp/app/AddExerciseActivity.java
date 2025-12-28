package fitApp.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.*;

public class AddExerciseActivity extends AppCompatActivity {
    public static final String EXTRA_NEW_EXERCISE = "de.whz.who_fit.NEW_EXERCISE";

    private Spinner spinnerCategory;
    private Spinner spinnerExercise;
    private EditText editTextDuration;
    private EditText editTextFrequency;
    private Button buttonSave;

    private Map<String, List<String>> exercisesMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_exercise);

        // View-Referenzen
        spinnerCategory  = findViewById(R.id.spinnerCategory);
        spinnerExercise  = findViewById(R.id.spinnerExercise);
        editTextDuration = findViewById(R.id.editTextDuration);
        editTextFrequency= findViewById(R.id.editTextFrequency);
        buttonSave       = findViewById(R.id.buttonSaveExercise);

        // Übungen initialisieren
        initExercisesMap();

        // Kategorie-Spinner befüllen
        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item,
                new ArrayList<>(exercisesMap.keySet())
        );
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(catAdapter);

        // Listener: bei Kategoriewechsel die Übungsliste anpassen
        spinnerCategory.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int pos, long id) {
                String category = (String) parent.getItemAtPosition(pos);
                List<String> list = exercisesMap.get(category);
                ArrayAdapter<String> exAdapter = new ArrayAdapter<>(
                        AddExerciseActivity.this,
                        android.R.layout.simple_spinner_item,
                        list
                );
                exAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                spinnerExercise.setAdapter(exAdapter);
            }

            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Speichern
        buttonSave.setOnClickListener(v -> saveExercise());
    }

    private void initExercisesMap() {
        exercisesMap = new LinkedHashMap<>();
        // Ausdauer-Übungen
        exercisesMap.put("Ausdauer", Arrays.asList(
                "Joggen", "Radfahren", "Klettern", "Burpees"
        ));
        // Kraft-Übungen (kein Equipment)
        exercisesMap.put("Kraft", Arrays.asList(
                "Kniebeugen", "Liegestütze", "Ausfallschritte", "Klimmzüge"
        ));
    }

    private void saveExercise() {
        String name       = spinnerExercise.getSelectedItem().toString();
        String duration   = editTextDuration.getText().toString() + " min";
        String frequency  = editTextFrequency.getText().toString() + "x pro Woche";
        String desc       = duration + " – " + frequency;
        String level      = "einfach"; // oder anhand Logik dynamisch setzen

        Exercise newEx    = new Exercise(name, desc, level);
        Intent result     = new Intent();
        result.putExtra(EXTRA_NEW_EXERCISE, newEx);
        setResult(Activity.RESULT_OK, result);
        finish();
    }
}