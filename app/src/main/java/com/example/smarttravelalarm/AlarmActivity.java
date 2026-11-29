package com.example.smarttravelalarm;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.widget.*;

public class AlarmActivity extends Activity {
    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this); root.setOrientation(1); root.setPadding(24,24,24,24);
        root.setBackgroundColor(0xFFF4F8FA); setContentView(root);
        TextView title = new TextView(this); title.setText("Travel Alarm"); title.setTextSize(26);
        title.setTypeface(null,Typeface.BOLD); title.setTextColor(0xFF103B50); root.addView(title);

        android.content.SharedPreferences prefs = getSharedPreferences("travel_data",MODE_PRIVATE);
        String destination = prefs.getString("destination","Not set");
        String start = prefs.getString("start","Not set");
        String transport = prefs.getString("transport","Not set");
        TextView journey = new TextView(this);
        journey.setText("\nJourney: " + start + " → " + destination + "\nTransport: " + transport);
        journey.setTextSize(17); root.addView(journey);

        TextView heading = new TextView(this); heading.setText("\nBefore you get down, check your luggage:");
        heading.setTextSize(18); heading.setTypeface(null,Typeface.BOLD); root.addView(heading);

        String raw = prefs.getString("bags","");
        int count=0;
        if (!raw.isEmpty()) for (String item : raw.split("\\n")) {
            String[] p=item.split("\\|",2);
            if (p.length==2) {
                count++;
                CheckBox cb = new CheckBox(this); cb.setText(p[0]); cb.setChecked(Boolean.parseBoolean(p[1])); cb.setEnabled(false); root.addView(cb);
            }
        }
        TextView total = new TextView(this); total.setText("\nTotal bags registered: " + count); total.setTextSize(17); root.addView(total);
        TextView disclaimer = new TextView(this);
        disclaimer.setText("\nDemo mode: this screen displays your journey and bag list. GPS-based automatic alarm triggering will be added in the next phase.");
        disclaimer.setTextSize(14); disclaimer.setTextColor(0xFF52636B); root.addView(disclaimer);
    }
}
