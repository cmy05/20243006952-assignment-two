package com.example.assignmenttwo;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Hosts the game screen. Its only job is to wire the views of the 3x3 grid
 * into a {@link GameLogic} instance and start a round; all rules live in
 * GameLogic.
 */
public class GameActivity extends AppCompatActivity {

    private GameLogic gameLogic;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        // Collect the nine holes in index order 0-8 (left to right, top to bottom).
        int[] holeIds = {
                R.id.iv_without_mole_01, R.id.iv_without_mole_02, R.id.iv_without_mole_03,
                R.id.iv_without_mole_04, R.id.iv_without_mole_05, R.id.iv_without_mole_06,
                R.id.iv_without_mole_07, R.id.iv_without_mole_08, R.id.iv_without_mole_09
        };
        ArrayList<ImageView> moleViews = new ArrayList<>(holeIds.length);
        for (int holeId : holeIds) {
            moleViews.add(findViewById(holeId));
        }

        TextView scoreTextView = findViewById(R.id.tv_score_text);
        TextView timerTextView = findViewById(R.id.tv_timer_text);

        gameLogic = new GameLogic(this, moleViews, scoreTextView, timerTextView);
        gameLogic.startGame();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop the Handler loop and CountDownTimer so neither can fire after
        // the activity has gone (Back pressed or round completed).
        if (gameLogic != null) {
            gameLogic.stopGame();
        }
    }
}
