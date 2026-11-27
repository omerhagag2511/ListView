package com.example.listview;

import static com.example.listview.R.id.infoText;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        ListView listView = findViewById(R.id.listView);
        TextView infoText = findViewById(R.id.infoText);
        Button backButton = findViewById(R.id.backButton);

        // get the data that the first activity sent
        long start = getIntent().getLongExtra("start", 0);
        long step = getIntent().getLongExtra("step", 1);
        int base = getIntent().getIntExtra("base", 10);


        ArrayList<Long> numbers = new ArrayList<>();
        ArrayList<String> labels = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            long num = start + step * i;
            numbers.add(num);
            labels.add(Long.toString(num, base));
        }

        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this, R.layout.item_number, R.id.numberButton, labels);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            long number = numbers.get(position);

            String text = "Binary: " + Long.toBinaryString(number) + "\n"
                    + "Decimal: " + number + "\n"
                    + "Hexadecimal: " + Long.toHexString(number) + "\n"
                    + (number % 2 == 0 ? "Even" : "Odd") + "\n"
                    + "Active bits: " + Long.bitCount(number);

            infoText.setText(text);
        });

        backButton.setOnClickListener(v -> finish());
    }
}