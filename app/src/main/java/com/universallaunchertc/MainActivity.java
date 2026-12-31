package com.universallaunchertc;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class MainActivity extends Activity {

    LinearLayout layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 30, 35, 30);
        layout.setBackgroundColor(Color.rgb(10, 20, 38));

        scroll.addView(layout);

        TextView title = new TextView(this);
        title.setText("UNIVERSAL LAUNCHER TC");
        title.setTextSize(30);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(10, 20, 10, 20);

        layout.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText("TOKO APLIKASI ANDROID TV");
        subtitle.setTextSize(18);
        subtitle.setTextColor(Color.CYAN);
        subtitle.setGravity(Gravity.CENTER);
        layout.addView(subtitle);

        addApp("AURA TV", "Aplikasi hiburan Android TV");
        addApp("APLIKASI TV", "Koleksi aplikasi televisi");
        addApp("MEDIA PLAYER", "Pemutar media Android");
        addApp("APLIKASI LAINNYA", "Koleksi aplikasi terbaru");

        setContentView(scroll);
    }

    private void addApp(String name, String description) {

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(25, 20, 25, 20);
        card.setBackgroundColor(Color.rgb(25, 42, 65));

        LinearLayout.LayoutParams params =
            new LinearLayout.LayoutParams(
                -1, -2
            );

        params.setMargins(0, 18, 0, 0);

        card.setLayoutParams(params);

        TextView appName = new TextView(this);
        appName.setText(name);
        appName.setTextColor(Color.WHITE);
        appName.setTextSize(22);

        TextView appDescription = new TextView(this);
        appDescription.setText(description);
        appDescription.setTextColor(Color.LTGRAY);
        appDescription.setTextSize(15);

        card.addView(appName);
        card.addView(appDescription);

        layout.addView(card);
    }
}
