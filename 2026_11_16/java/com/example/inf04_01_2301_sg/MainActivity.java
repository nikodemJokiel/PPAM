package com.example.inf04_01_2301_sg;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Space;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    String[] positions = {"Kierownik", "Starszy programista", "Młodszy programista", "Tester"};
    String password = "";
    EditText inputName, inputSurname, characterCount;
    Spinner spinnerPosition;
    CheckBox lettersCb, digitsCb, specialCharactersCb;
    Button generatePassword, submit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        inputName = findViewById(R.id.inputName);
        inputSurname = findViewById(R.id.inputSurname);
        characterCount = findViewById(R.id.characterCount);
        spinnerPosition = findViewById(R.id.spinnerPosition);
        lettersCb = findViewById(R.id.letters);
        digitsCb = findViewById(R.id.digits);
        specialCharactersCb = findViewById(R.id.specialCharacters);
        generatePassword = findViewById(R.id.generatePassword);
        submit = findViewById(R.id.submit);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, positions);
        spinnerPosition.setAdapter(adapter);
        adapter.notifyDataSetChanged();

        generatePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String letters = "qwertyuiopasdfghjklzxcvbnm";
                String capitalLetters = "QWERTYUIOPASDFGHJKLZXCVBNM";
                String digits = "1234567890";
                String specialCharacters = "!@#$%^&*()-_=+";

                int count = Integer.parseInt(characterCount.getText().toString());
                Random random = new Random();
                if (lettersCb.isChecked() && count > 0) {
                    password += capitalLetters.charAt(random.nextInt(capitalLetters.length()));
                    count -= 1;
                }
                if (digitsCb.isChecked() && count > 0) {
                    password += digits.charAt(random.nextInt(digits.length()));
                    count -= 1;
                }
                if (specialCharactersCb.isChecked() && count > 0) {
                    password += specialCharacters.charAt(random.nextInt(specialCharacters.length()));
                }

                for (int i = 0; i < count; i++) {
                    password += letters.charAt(random.nextInt(letters.length()));
                }

                new AlertDialog.Builder(MainActivity.this)
                        //.setTitle("Wygenerowane hasło")
                        .setMessage(password)
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String spinnerValue = spinnerPosition.getSelectedItem().toString();
                new AlertDialog.Builder(MainActivity.this)
                        //.setTitle("Dane pracownika")
                        .setMessage("Dane pracownika: " + inputName.getText() + " " + inputSurname.getText() + " " + spinnerValue + " Hasło: " + password)
                        .setPositiveButton("OK", null)
                        .show();
            }
        });

    }
}