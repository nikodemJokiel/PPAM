package com.example.inf04_02_2401_sg;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView result, ageLabel;
    Button buttonOK;
    ListView listViewSpecies;
    SeekBar seekBarAge;
    EditText name, appointment, time;

    ArrayList<String> speciesArray = new ArrayList<String>();
    String speciesName = "";
    int age;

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

        speciesArray.add("Pies");
        speciesArray.add("Kot");
        speciesArray.add("Świnka Morska");

        listViewSpecies = findViewById(R.id.listViewSpecies);
        result = findViewById(R.id.result);
        ageLabel = findViewById(R.id.ageLabel);
        buttonOK = findViewById(R.id.buttonOK);
        seekBarAge = findViewById(R.id.seekBarAge);
        name = findViewById(R.id.name);
        appointment = findViewById(R.id.appointment);
        time = findViewById(R.id.time);


        ArrayAdapter<String> adapter = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, speciesArray);
        listViewSpecies.setAdapter(adapter);

        listViewSpecies.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    seekBarAge.setMax(18);
                } else if (position == 1) {
                    seekBarAge.setMax(20);
                } else if (position == 2) {
                    seekBarAge.setMax(9);
                }
                speciesName = listViewSpecies.getItemAtPosition(position).toString();
            }
        });

        seekBarAge.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                ageLabel.setText("Ile ma lat? " + progress);
                age = progress;

            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        buttonOK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                result.setText(name.getText() + ", " + speciesName + ", " + age + ", " + appointment.getText() + ", " + time.getText());
            }
        });
    }
}