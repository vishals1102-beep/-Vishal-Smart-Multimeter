package com.vishal.smartmultimeter;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;
import android.widget.LinearLayout;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

 @Override
protected void onCreate(Bundle savedInstanceState) {
 super.onCreate(savedInstanceState); LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL); root.setPadding(48, 48, 48, 48);
 TextView title = new TextView(this); title.setText("Vishal Smart Multimeter"); title.setTextSize(22f); title.setPadding(0, 0, 0, 32); root.addView(title); Button btn = new Button(this); btn.setText("Live Voltage Reading"); root.addView(btn); setContentView(root);
 }
}
