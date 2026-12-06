package com.example.inf04_01_2306_sg;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    RadioButton rbPocztowka, rbList, rbPaczka;
    Button btnSprawdzCene, btnZatwierdz;
    ImageView ivObrazPrzesylki;
    TextView tvCena;
    EditText etUlica, etKodPocztowy, etMiasto;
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

        rbPocztowka = findViewById(R.id.rbPocztowka);
        rbList = findViewById(R.id.rbList);
        rbPaczka = findViewById(R.id.rbPaczka);
        btnSprawdzCene = findViewById(R.id.btnSprawdzCene);
        btnZatwierdz = findViewById(R.id.btnZatwierdz);
        ivObrazPrzesylki = findViewById(R.id.ivObrazPrzesylki);
        tvCena = findViewById(R.id.tvCena);
        etUlica = findViewById(R.id.etUlica);
        etKodPocztowy = findViewById(R.id.etKodPocztowy);
        etMiasto = findViewById(R.id.etMiasto);

        btnSprawdzCene.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (rbPocztowka.isChecked()) {
                    ivObrazPrzesylki.setImageResource(R.drawable.pocztowka);
                    tvCena.setText("Cena: 1 zł");
                } else if (rbList.isChecked()) {
                    ivObrazPrzesylki.setImageResource(R.drawable.list);
                    tvCena.setText("Cena: 1,5 zł");
                } else if (rbPaczka.isChecked()) {
                    ivObrazPrzesylki.setImageResource(R.drawable.paczka);
                    tvCena.setText("Cena: 10 zł");
                }
            }
        });

        btnZatwierdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String kodPocztowy = etKodPocztowy.getText().toString().trim();

                if (kodPocztowy.length() != 5) {
                    Toast.makeText(MainActivity.this, "Nieprawidłowa liczba cyfr w kodzie pocztowym", Toast.LENGTH_SHORT).show();
                    return;
                }

                if (!kodPocztowy.matches("\\d+")) {
                    Toast.makeText(MainActivity.this, "Kod pocztowy powinien się składać z samych cyfr", Toast.LENGTH_SHORT).show();
                    return;
                }

                Toast.makeText(MainActivity.this, "Dane przesyłki zostały wprowadzone", Toast.LENGTH_SHORT).show();
            }
        });

    }
}