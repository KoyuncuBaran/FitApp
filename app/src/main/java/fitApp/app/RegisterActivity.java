package fitApp.app;


import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Aktivität zum Erfassen von Name, Alter, Geschlecht, Größe und Gewicht beim ersten Start.
 * Berechnet und speichert automatisch den BMI.
 */
public class RegisterActivity extends AppCompatActivity {

    private EditText editTextName, editTextAge, editTextHeight, editTextWeight;
    private Button buttonSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Prüfen, ob der Nutzer schon registriert ist
        SharedPreferences prefs = getSharedPreferences("user_prefs", MODE_PRIVATE);
        boolean isRegistered = prefs.getBoolean("is_registered", false);

        if (isRegistered) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        setContentView(R.layout.activity_register);

        // Views referenzieren
        editTextName = findViewById(R.id.editTextName);
        editTextAge = findViewById(R.id.editTextAge);
        editTextHeight = findViewById(R.id.editTextHeight);
        editTextWeight = findViewById(R.id.editTextWeight);
        buttonSave = findViewById(R.id.buttonSave);

        buttonSave.setOnClickListener(v -> {
            String name = editTextName.getText().toString().trim();
            String age = editTextAge.getText().toString().trim();
            String heightStr = editTextHeight.getText().toString().trim();
            String weightStr = editTextWeight.getText().toString().trim();

            RadioGroup genderGroup = findViewById(R.id.radioGroupGender);
            int checkedId = genderGroup.getCheckedRadioButtonId();

            if (name.isEmpty() || age.isEmpty() || heightStr.isEmpty() || weightStr.isEmpty() || checkedId == -1) {
                Toast.makeText(this, "Bitte alle Felder ausfüllen", Toast.LENGTH_SHORT).show();
                return;
            }

            String gender = ((RadioButton) findViewById(checkedId)).getText().toString();

            // BMI berechnen
            float heightM = Integer.parseInt(heightStr) / 100f;
            float weightKg = Float.parseFloat(weightStr);
            float bmi = weightKg / (heightM * heightM);

            // Werte speichern
            prefs.edit()
                    .putString("name", name)
                    .putString("age", age)
                    .putString("gender", gender)
                    .putString("height", heightStr)
                    .putString("weight", weightStr)
                    .putFloat("bmi", bmi)
                    .putBoolean("is_registered", true)
                    .apply();

            Toast.makeText(this, "Daten gespeichert. Dein BMI: " + String.format("%.1f", bmi), Toast.LENGTH_LONG).show();

            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
