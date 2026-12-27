
package com.vishal.smartmultimeter;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    TextView voltageText;
    TextView statusText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 35, 35, 35);
        layout.setGravity(Gravity.CENTER);
        layout.setBackgroundColor(Color.rgb(15, 25, 40));

        TextView title = new TextView(this);
        title.setText("VISHAL SMART MULTIMETER");
        title.setTextSize(24);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        voltageText = new TextView(this);
        voltageText.setText("DC Voltage: 0.00 V");
        voltageText.setTextSize(30);
        voltageText.setTextColor(Color.GREEN);
        voltageText.setGravity(Gravity.CENTER);
        voltageText.setPadding(0, 50, 0, 30);
        layout.addView(voltageText);

        statusText = new TextView(this);
        statusText.setText("Arduino UNO R3 : Disconnected");
        statusText.setTextSize(16);
        statusText.setTextColor(Color.YELLOW);
        statusText.setGravity(Gravity.CENTER);
        layout.addView(statusText);

        Button bluetoothButton = new Button(this);
        bluetoothButton.setText("CONNECT HC-05 BLUETOOTH");
        layout.addView(bluetoothButton);

        Button voltageButton = new Button(this);
        voltageButton.setText("LIVE VOLTAGE READING");
        layout.addView(voltageButton);

        Button waveformButton = new Button(this);
        waveformButton.setText("DC BOOTING WAVEFORM");
        layout.addView(waveformButton);

        Button testingButton = new Button(this);
        testingButton.setText("MOBILE REPAIR TESTING");
        layout.addView(testingButton);

        setContentView(layout);
    }
}
