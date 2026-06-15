package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.Button;

public class GameStory extends AppCompatActivity {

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

        setContentView(R.layout.activity_game_story);

        GameStory.mediaPlayer = MediaPlayer.create(this, R.raw.type1);
        GameStory.mediaPlayer.start();

        Button changeActivityBTN = findViewById(R.id.button3);
        changeActivityBTN.setOnClickListener(v -> {
            GameStory.mediaPlayer.stop();
            changeActivity();
        });

        Typewriter txtView = findViewById(R.id.type_Character);
        txtView.setText("");
        txtView.setCharacterDelay(150);
        txtView.animateText("One day there was an alien that was lost in space. He got seperated from his Spaceship. Your goal is to help him navigate through obstacles safely and find his spaceship...");
    }

    private void changeActivity() {
        Intent intent = new Intent(this, NewActivity.class);
        startActivity(intent);
        finish();
    }
}
