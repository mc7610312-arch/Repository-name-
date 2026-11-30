package com.redmagichub;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.TextView;
import android.widget.LinearLayout;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(17);
        layout.setBackgroundColor(Color.rgb(15,15,25));

        TextView title = new TextView(this);
        title.setText("REDMAGIC HUB");
        title.setTextSize(30);
        title.setTextColor(Color.RED);
        title.setGravity(17);

        TextView subtitle = new TextView(this);
        subtitle.setText("Gaming Hub");
        subtitle.setTextSize(18);
        subtitle.setTextColor(Color.WHITE);
        subtitle.setGravity(17);

        layout.addView(title);
        layout.addView(subtitle);

        setContentView(layout);
    }
}
