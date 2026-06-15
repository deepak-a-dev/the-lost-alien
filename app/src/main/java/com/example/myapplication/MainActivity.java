package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    static MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        controller.hide(WindowInsetsCompat.Type.systemBars());
        controller.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);

        setContentView(R.layout.activity_main);

        MainActivity.mediaPlayer = MediaPlayer.create(this, R.raw.music);
        if (MainActivity.mediaPlayer != null) {
            MainActivity.mediaPlayer.setLooping(true);
            MainActivity.mediaPlayer.start();
        }

        Button changeActivityBTN = findViewById(R.id.button);
        Button changeActivityBTN2 = findViewById(R.id.button2);
        Button changeActivityBTN6 = findViewById(R.id.button6);

        changeActivityBTN6.setOnClickListener(v -> changeActivity());
        changeActivityBTN.setOnClickListener(v -> changeActivity1());
        changeActivityBTN2.setOnClickListener(v -> {
            finish();
            System.exit(0);
        });
    }

    private void changeActivity() {
        Intent intent = new Intent(this, GameStory.class);
        startActivity(intent);
        finish();
    }

    private void changeActivity1() {
        Intent intent = new Intent(this, NewActivity.class);
        startActivity(intent);
        finish();
    }
}
