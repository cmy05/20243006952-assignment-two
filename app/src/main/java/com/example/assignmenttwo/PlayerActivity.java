package com.example.assignmenttwo;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

/**
 * End-of-game screen. Shows the score achieved, collects the player's name
 * and avatar colour, records the result in the {@link Leaderboard} singleton
 * and then opens {@link LeaderboardActivity}.
 */
public class PlayerActivity extends AppCompatActivity {

    /** Intent extra carrying the final score from GameActivity. */
    public static final String EXTRA_FINAL_SCORE =
            "com.example.assignmenttwo.EXTRA_FINAL_SCORE";

    /** Avatar drawables in the same order as the RadioButtons in the layout. */
    private static final int[] AVATAR_RESOURCES = {
            R.drawable.img_grey_mole,
            R.drawable.img_blue_mole,
            R.drawable.img_orange_mole,
            R.drawable.img_green_mole,
            R.drawable.img_purple_mole,
            R.drawable.img_pink_mole
    };

    private TextView tv_playerscore;
    private EditText et_playername;
    private RadioGroup rg_avatar;
    private int finalScore;
    private Leaderboard leaderboardInstance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_player);

        tv_playerscore = findViewById(R.id.tv_playerscore);
        et_playername = findViewById(R.id.et_playername);
        rg_avatar = findViewById(R.id.rg_avatar);

        finalScore = getIntent().getIntExtra(EXTRA_FINAL_SCORE, 0);
        tv_playerscore.setText(getString(R.string.score_format, finalScore));

        leaderboardInstance = Leaderboard.getInstance();
    }

    /**
     * Called by the Submit button (android:onClick). Validates the name and
     * avatar choice, adds the result to the leaderboard and moves on.
     */
    public void onclickSubmit(View view) {
        String playerName = et_playername.getText().toString().trim();
        if (playerName.isEmpty()) {
            et_playername.setError(getString(R.string.error_name_required));
            et_playername.requestFocus();
            return;
        }

        int checkedAvatarId = rg_avatar.getCheckedRadioButtonId();
        if (checkedAvatarId == View.NO_ID) {
            Toast.makeText(this, R.string.error_avatar_required, Toast.LENGTH_SHORT).show();
            return;
        }

        // The RadioButtons are declared in the same order as AVATAR_RESOURCES,
        // so the checked child's index selects the matching mole colour.
        int avatarIndex = rg_avatar.indexOfChild(findViewById(checkedAvatarId));
        if (avatarIndex < 0 || avatarIndex >= AVATAR_RESOURCES.length) {
            return;
        }
        Drawable avatar = ContextCompat.getDrawable(this, AVATAR_RESOURCES[avatarIndex]);
        if (avatar == null) {
            return;
        }

        Player player = new Player(playerName, avatar, finalScore);
        leaderboardInstance.updateLeaderboard(player);

        startActivity(new Intent(this, LeaderboardActivity.class));
        finish();
    }
}
