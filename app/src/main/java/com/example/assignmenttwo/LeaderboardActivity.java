package com.example.assignmenttwo;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * Displays the top five scores from the {@link Leaderboard} singleton. The
 * layout contains five identical rows whose IDs end in 1-5; rows without a
 * corresponding player are hidden.
 */
public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        ImageView[] avatarViews = {
                findViewById(R.id.iv_leaderboard_avatar1),
                findViewById(R.id.iv_leaderboard_avatar2),
                findViewById(R.id.iv_leaderboard_avatar3),
                findViewById(R.id.iv_leaderboard_avatar4),
                findViewById(R.id.iv_leaderboard_avatar5)
        };
        TextView[] nameViews = {
                findViewById(R.id.tv_leaderboard_name1),
                findViewById(R.id.tv_leaderboard_name2),
                findViewById(R.id.tv_leaderboard_name3),
                findViewById(R.id.tv_leaderboard_name4),
                findViewById(R.id.tv_leaderboard_name5)
        };
        TextView[] scoreViews = {
                findViewById(R.id.tv_leaderboard_score1),
                findViewById(R.id.tv_leaderboard_score2),
                findViewById(R.id.tv_leaderboard_score3),
                findViewById(R.id.tv_leaderboard_score4),
                findViewById(R.id.tv_leaderboard_score5)
        };

        ArrayList<Player> leaderboard = Leaderboard.getInstance().getLeaderboard();

        for (int i = 0; i < avatarViews.length; i++) {
            if (i < leaderboard.size()) {
                Player player = leaderboard.get(i);
                avatarViews[i].setImageDrawable(player.getPlayerAvatar());
                avatarViews[i].setContentDescription(getString(
                        R.string.player_avatar_description, player.getPlayerName()));
                nameViews[i].setText(getString(
                        R.string.leaderboard_entry_format, player.getPlayerName()));
                scoreViews[i].setText(getString(
                        R.string.score_value_format, player.getPlayerScore()));

                avatarViews[i].setVisibility(View.VISIBLE);
                nameViews[i].setVisibility(View.VISIBLE);
                scoreViews[i].setVisibility(View.VISIBLE);
            } else {
                avatarViews[i].setVisibility(View.INVISIBLE);
                nameViews[i].setVisibility(View.INVISIBLE);
                scoreViews[i].setVisibility(View.INVISIBLE);
            }
        }
    }
}
