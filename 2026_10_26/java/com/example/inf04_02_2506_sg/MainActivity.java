package com.example.inf04_02_2506_sg;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.OutputStream;

public class MainActivity extends AppCompatActivity {
    EditText keyInput;
    EditText textInput;
    TextView encryptedText;
    Button encryptButton;
    Button saveButton;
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
        setTitle("Szyfrowanie. Wykonane przez 00000000000");

        keyInput = findViewById(R.id.keyInput);
        textInput = findViewById(R.id.textInput);
        encryptedText = findViewById(R.id.encryptedText);
        encryptButton = findViewById(R.id.encryptButton);
        saveButton = findViewById(R.id.saveButton);

        encryptButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int key;
                try {
                    key = Integer.parseInt(keyInput.getText().toString());
                } catch (NumberFormatException e) {
                    key = 0;
                }
                String text = textInput.getText().toString();
                String result = encrypt(text, key);
                encryptedText.setText(result);
            }
        });

        saveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                intent.addCategory(Intent.CATEGORY_OPENABLE);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TITLE, "szyfr.txt");
                startActivityForResult(intent, 1);
            }
        });

    }
    String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();
        key = key % 26;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'a' && c <= 'z') {
                int newChar = c + key;
                if (newChar > 'z') newChar -= 26;
                if (newChar < 'a') newChar += 26;
                result.append((char) newChar);
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            try {
                OutputStream os = getContentResolver().openOutputStream(data.getData());
                os.write(encryptedText.getText().toString().getBytes());
                os.close();
            } catch (Exception e) {
            }
        }
    }
}