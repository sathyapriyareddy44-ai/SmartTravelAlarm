package com.example.smarttravelalarm;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Typeface;
import android.view.View;
import android.widget.*;
import java.util.*;

public class LuggageActivity extends Activity {
    LinearLayout root, list;
    EditText bagInput;
    ArrayList<String> bags = new ArrayList<>();
    ArrayList<Boolean> checked = new ArrayList<>();

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        root = new LinearLayout(this); root.setOrientation(1); root.setPadding(24,24,24,24);
        root.setBackgroundColor(0xFFF4F8FA); setContentView(root);
        TextView title = new TextView(this); title.setText("My Luggage"); title.setTextSize(25);
        title.setTypeface(null, Typeface.BOLD); title.setTextColor(0xFF103B50); root.addView(title);
        TextView info = new TextView(this); info.setText("Add every bag you are carrying. Tick a bag when you have collected it."); info.setPadding(0,12,0,12); root.addView(info);
        bagInput = new EditText(this); bagInput.setHint("Example: Blue backpack"); root.addView(bagInput);
        Button add = new Button(this); add.setText("Add Bag"); add.setAllCaps(false); root.addView(add);
        list = new LinearLayout(this); list.setOrientation(1); root.addView(list);
        loadBags(); render();
        add.setOnClickListener(v -> {
            String name = bagInput.getText().toString().trim();
            if (name.isEmpty()) { Toast.makeText(this,"Enter a bag name",Toast.LENGTH_SHORT).show(); return; }
            bags.add(name); checked.add(false); bagInput.setText(""); saveBags(); render();
        });
    }

    private void loadBags() {
        String raw = getSharedPreferences("travel_data",MODE_PRIVATE).getString("bags","");
        if (!raw.isEmpty()) for (String item : raw.split("\\n")) {
            String[] p = item.split("\\|",2);
            if (p.length == 2) { bags.add(p[0]); checked.add(Boolean.parseBoolean(p[1])); }
        }
    }
    private void saveBags() {
        StringBuilder s = new StringBuilder();
        for (int i=0;i<bags.size();i++) s.append(bags.get(i).replace("|"," ")).append("|").append(checked.get(i)).append("\n");
        getSharedPreferences("travel_data",MODE_PRIVATE).edit().putString("bags",s.toString()).apply();
    }
    private void render() {
        list.removeAllViews();
        TextView count = new TextView(this); count.setText("Total bags: " + bags.size()); count.setTextSize(18); count.setTypeface(null,Typeface.BOLD); count.setPadding(0,18,0,8); list.addView(count);
        for (int i=0;i<bags.size();i++) {
            final int index=i;
            CheckBox cb = new CheckBox(this); cb.setText(bags.get(i)); cb.setChecked(checked.get(i));
            cb.setOnCheckedChangeListener((button, value) -> { checked.set(index,value); saveBags(); });
            list.addView(cb);
        }
    }
}
