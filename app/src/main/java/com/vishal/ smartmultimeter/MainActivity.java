package com.vishal.smartmultimeter;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Button;

public class MainActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(30, 40, 30, 40);
        layout.setBackgroundColor(Color.BLACK);

        TextView title = new TextView(this);
        title.setText("VISHAL SMART MULTIMETER");
        title.setTextColor(Color.GREEN);
        title.setTextSize(24);
        layout.addView(title);

        TextView voltage = new TextView(this);
        voltage.setText("DC Voltage: 0.00 V");
        voltage.setTextColor(Color.WHITE);
        voltage.setTextSize(22);
        layout.addView(voltage);

        Button connect = new Button(this);
        connect.setText("CONNECT HC-05 BLUETOOTH");
        layout.addView(connect);

        Button test = new Button(this);
        test.setText("DC BOOTING WAVEFORM");
        layout.addView(test);

        TextView status = new TextView(this);
        status.setText("STATUS: NOT CONNECTED");
        status.setTextColor(Color.YELLOW);
        layout.addView(status);

        setContentView(layout);
    }
}
