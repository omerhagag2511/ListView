package com.example.listview;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText startInput = findViewById(R.id.startInput);
        EditText stepInput = findViewById(R.id.stepInput);
        RadioGroup baseGroup = findViewById(R.id.baseGroup);
        Button sendButton = findViewById(R.id.sendButton);

        sendButton.setOnClickListener(v -> {
            String startText = startInput.getText().toString();
            String stepText = stepInput.getText().toString();

            if (startText.isEmpty() || stepText.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill in both numbers", Toast.LENGTH_SHORT).show();
                return;
            }

            long start = Long.parseLong(startText);
            long step = Long.parseLong(stepText);

            if (step == 0) {
                Toast.makeText(MainActivity.this, "The jump distance must be bigger than 0", Toast.LENGTH_SHORT).show();
                return;
            }

            int base;
            int checkedId = baseGroup.getCheckedRadioButtonId();
            if (checkedId == R.id.radioBinary) {
                base = 2;
            } else if (checkedId == R.id.radioHex) {
                base = 16;
            } else {
                base = 10;
            }

            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("start", start);
            intent.putExtra("step", step);
            intent.putExtra("base", base);
            startActivity(intent);
        });
    }
}