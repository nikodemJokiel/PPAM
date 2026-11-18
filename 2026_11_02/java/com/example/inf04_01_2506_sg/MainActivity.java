package com.example.inf04_01_2506_sg;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView colorField, values, rValue, gValue, bValue;
    SeekBar rBar, gBar, bBar;
    Button getColor;
    int r = 255;
    int g = 255;
    int b = 255;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        colorField = findViewById(R.id.colorField);
        values = findViewById(R.id.values);
        rValue = findViewById(R.id.rValue);
        gValue = findViewById(R.id.gValue);
        bValue = findViewById(R.id.bValue);
        rBar = findViewById(R.id.rBar);
        gBar = findViewById(R.id.gBar);
        bBar = findViewById(R.id.bBar);
        getColor = findViewById(R.id.getColor);

        rBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                rValue.setText(String.valueOf(progress));
                r = progress;
                colorField.setBackgroundColor(Color.rgb(r,g,b));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        gBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                gValue.setText(String.valueOf(progress));
                g = progress;
                colorField.setBackgroundColor(Color.rgb(r,g,b));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });

        bBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                bValue.setText(String.valueOf(progress));
                b = progress;
                colorField.setBackgroundColor(Color.rgb(r,g,b));
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });


        getColor.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                values.setText(r + ", " + g + ", " + b);
                values.setBackgroundColor(Color.rgb(r,g,b));
            }
        });


    }
}