package com.example.smarttravelalarm;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;

public class MainActivity extends Activity {
    LinearLayout root;
    int pad = 24;

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(pad,pad,pad,pad);
        root.setBackgroundColor(0xFFF4F8FA);
        setContentView(root);

        TextView title = new TextView(this);
        title.setText("Smart Travel Alarm");
        title.setTextSize(28);
        title.setTypeface(null, Typeface.BOLD);
        title.setTextColor(0xFF103B50);
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("Wake up on time. Reach your destination. Remember every bag.");
        subtitle.setTextSize(15);
        subtitle.setTextColor(0xFF52636B);
        subtitle.setPadding(0,8,0,28);
        root.addView(subtitle);

        addButton("Set Journey", JourneyActivity.class);
        addButton("My Luggage", LuggageActivity.class);
        addButton("Alarm & Travel Checklist", AlarmActivity.class);

        TextView note = new TextView(this);
        note.setText("\nTip: Add your bags before starting your journey. The alarm screen will show your saved luggage checklist.");
        note.setTextSize(14);
        note.setTextColor(0xFF52636B);
        root.addView(note);
    }

    private void addButton(String text, Class<?> target) {
        Button button = new Button(this);
        button.setText(text);
        button.setAllCaps(false);
        button.setTextSize(17);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 8, 0, 8);
        root.addView(button, lp);
        button.setOnClickListener(v -> startActivity(new Intent(this, target)));
    }
}
