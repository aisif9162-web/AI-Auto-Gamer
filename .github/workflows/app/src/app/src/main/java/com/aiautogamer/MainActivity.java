
package com.aiautogamer;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {

    private TextView status;
    private TextView information;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(30, 30, 30, 30);
        layout.setBackgroundColor(Color.rgb(16, 21, 34));

        TextView title = new TextView(this);
        title.setText("AI AUTO GAMER");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(69, 165, 255));
        title.setGravity(Gravity.CENTER);

        status = new TextView(this);
        status.setText("SYSTEM: READY");
        status.setTextSize(20);
        status.setTextColor(Color.GREEN);
        status.setGravity(Gravity.CENTER);
        status.setPadding(10, 35, 10, 20);

        information = new TextView(this);
        information.setText(
            "AI Auto Gamer is installed.\n\n" +
            "Screen detection: Not connected\n" +
            "Auto Touch: Not connected\n\n" +
            "Next: Connect Android screen capture."
        );
        information.setTextSize(16);
        information.setTextColor(Color.WHITE);
        information.setGravity(Gravity.CENTER);

        Button start = new Button(this);
        start.setText("START AI");
        start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                status.setText("WAITING FOR SCREEN CAPTURE");
                information.setText(
                    "AI is not controlling the game yet.\n" +
                    "Screen capture and touch control must be connected."
                );
            }
        });

        Button stop = new Button(this);
        stop.setText("STOP AI");
        stop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                status.setText("SYSTEM: STOPPED");
                information.setText("AI Auto Gamer is stopped.");
            }
        });

        layout.addView(title);
        layout.addView(status);
        layout.addView(information);
        layout.addView(start);
        layout.addView(stop);

        setContentView(layout);
    }
}
