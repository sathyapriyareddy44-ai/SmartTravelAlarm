package com.example.smarttravelalarm;

import android.app.Activity;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.widget.*;

public class JourneyActivity extends Activity {
    EditText startInput, destinationInput;
    RadioGroup transportGroup;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = screen("Journey Details");
        startInput = field(root, "Starting location");
        destinationInput = field(root, "Destination");

        TextView label = new TextView(this);
        label.setText("Travel by");
        label.setTextSize(17);
        label.setTypeface(null, Typeface.BOLD);
        label.setPadding(0,18,0,6);
        root.addView(label);

        transportGroup = new RadioGroup(this);
        transportGroup.setOrientation(RadioGroup.HORIZONTAL);
        RadioButton bus = new RadioButton(this); bus.setText("Bus"); bus.setId(1);
        RadioButton train = new RadioButton(this); train.setText("Train"); train.setId(2);
        transportGroup.addView(bus); transportGroup.addView(train); bus.setChecked(true);
        root.addView(transportGroup);

        Button save = new Button(this); save.setText("Save Journey"); save.setAllCaps(false);
        root.addView(save);
        save.setOnClickListener(v -> {
            String from = startInput.getText().toString().trim();
            String to = destinationInput.getText().toString().trim();
            if (from.isEmpty() || to.isEmpty()) {
                Toast.makeText(this, "Enter both starting location and destination", Toast.LENGTH_SHORT).show();
                return;
            }
            String transport = transportGroup.getCheckedRadioButtonId() == 2 ? "Train" : "Bus";
            getSharedPreferences("travel_data", MODE_PRIVATE).edit()
                .putString("start", from).putString("destination", to)
                .putString("transport", transport).apply();
            Toast.makeText(this, "Journey saved!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }

    private LinearLayout screen(String heading) {
        LinearLayout root = new LinearLayout(this); root.setOrientation(1);
        root.setPadding(24,24,24,24); root.setBackgroundColor(0xFFF4F8FA);
        setContentView(root);
        TextView title = new TextView(this); title.setText(heading); title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD); title.setTextColor(0xFF103B50);
        root.addView(title); return root;
    }
    private EditText field(LinearLayout root, String hint) {
        EditText e = new EditText(this); e.setHint(hint); e.setSingleLine(true);
        root.addView(e); return e;
    }
}
