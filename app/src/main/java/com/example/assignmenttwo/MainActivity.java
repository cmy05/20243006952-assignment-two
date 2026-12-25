package com.example.assignmenttwo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Launcher screen: displays the Whack-a-Mole banner and the two buttons that
 * open the game or the leaderboard.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Opens the game screen. This no-argument form matches the UML class
     * diagram; the overload below is the one called by android:onClick.
     */
    public void onClickPlay() {
        startActivity(new Intent(this, GameActivity.class));
    }

    /**
     * Called by the "Play Game" button (android:onClick passes the tapped view).
     */
    public void onClickPlay(View view) {
        onClickPlay();
    }

    /**
     * Opens the leaderboard. This no-argument form matches the UML class
     * diagram; the overload below is the one called by android:onClick.
     */
    public void onClickLeaderboard() {
        startActivity(new Intent(this, LeaderboardActivity.class));
    }

    /**
     * Called by the "Leaderboard" button (android:onClick passes the tapped view).
     */
    public void onClickLeaderboard(View view) {
        onClickLeaderboard();
    }
}
