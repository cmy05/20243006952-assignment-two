package com.example.assignmenttwo;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Random;

/**
 * Handles all of the game-play rules for a 30 second round of Whack-a-Mole.
 *
 * <p>The logic is deliberately kept out of {@link GameActivity}: it owns the
 * nine {@link Mole} objects, the repeating Handler loop that pops a mole up
 * each second, the CountDownTimer that runs the round and the score/timer
 * updates. When the timer finishes it passes the final score to
 * {@link PlayerActivity}.</p>
 */
public class GameLogic {

    private static final long MOLE_DISPLAY_TIME = 1000L;
    private static final long GAME_DURATION = 30000L;

    private int currentScore;
    private int timeRemaining;
    private int currentMoleIndex;

    private final Handler moleHandler;
    private Runnable moleRunnable;
    private CountDownTimer gameTimer;

    private final Random random;
    private final ArrayList<Mole> moles;
    private final TextView scoreTextView;
    private final TextView timerTextView;

    private boolean isGameRunning;
    private final Context context;

    /**
     * @param context       activity context used for resources and navigation
     * @param moleViews     the nine grid ImageViews, in index order 0-8
     * @param scoreText     TextView that displays the running score
     * @param timerText     TextView that displays the seconds remaining
     */
    public GameLogic(Context context, ArrayList<ImageView> moleViews,
                     TextView scoreText, TextView timerText) {
        this.context = context;
        this.scoreTextView = scoreText;
        this.timerTextView = timerText;
        this.moleHandler = new Handler(Looper.getMainLooper());
        this.random = new Random();
        this.currentMoleIndex = -1;
        this.timeRemaining = (int) (GAME_DURATION / 1000L);
        this.moles = new ArrayList<>();

        for (int i = 0; i < moleViews.size(); i++) {
            final Mole mole = new Mole(i, moleViews.get(i));
            moles.add(mole);
            mole.getImageView().setOnClickListener(view -> onMoleTapped(mole));
        }

        updateScoreText();
    }

    /**
     * Starts a fresh round: resets the score and timer, hides every mole and
     * starts both the countdown and the repeating mole loop.
     */
    public void startGame() {
        if (isGameRunning) {
            return;
        }
        currentScore = 0;
        currentMoleIndex = -1;
        timeRemaining = (int) (GAME_DURATION / 1000L);
        for (Mole mole : moles) {
            mole.setVisible(false);
        }
        isGameRunning = true;
        updateScoreText();
        timerTextView.setText(context.getString(R.string.time_format, timeRemaining));
        startTimer();
        startMoleLoop();
    }

    /**
     * Starts (or restarts) the 30 second countdown that ticks once per second.
     * On every tick the timer label is refreshed; when it finishes the game is
     * stopped and PlayerActivity is opened with the final score.
     */
    public void startTimer() {
        if (gameTimer != null) {
            gameTimer.cancel();
        }
        gameTimer = new CountDownTimer(GAME_DURATION, 1000L) {
            @Override
            public void onTick(long millisUntilFinished) {
                if (!isGameRunning) {
                    return;
                }
                // Ceiling keeps the first tick at 30 and the last at 1.
                timeRemaining = (int) Math.ceil(millisUntilFinished / 1000.0);
                timerTextView.setText(
                        context.getString(R.string.time_format, timeRemaining));
            }

            @Override
            public void onFinish() {
                if (!isGameRunning) {
                    return;
                }
                timeRemaining = 0;
                timerTextView.setText(context.getString(R.string.time_format, 0));
                stopGame();

                Intent intent = new Intent(context, PlayerActivity.class);
                intent.putExtra(PlayerActivity.EXTRA_FINAL_SCORE, currentScore);
                context.startActivity(intent);
                if (context instanceof Activity) {
                    ((Activity) context).finish();
                }
            }
        };
        gameTimer.start();
    }

    /**
     * Cancels the round and releases the Handler callbacks. Called by the
     * activity when it is destroyed (for example when Back is pressed) so a
     * finished or abandoned game can never update a dead screen.
     */
    public void stopGame() {
        isGameRunning = false;
        if (gameTimer != null) {
            gameTimer.cancel();
            gameTimer = null;
        }
        stopMoleLoop();
        hideMole();
    }

    /** Starts the repeating task that shows a random mole once per interval. */
    private void startMoleLoop() {
        stopMoleLoop();
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isGameRunning) {
                    return;
                }
                showMole(random.nextInt(moles.size()));
                // Re-post instead of sleeping so the UI thread is never blocked.
                moleHandler.postDelayed(this, MOLE_DISPLAY_TIME);
            }
        };
        moleHandler.post(moleRunnable);
    }

    /** Removes any pending mole task from the Handler queue. */
    private void stopMoleLoop() {
        if (moleRunnable != null) {
            moleHandler.removeCallbacks(moleRunnable);
            moleRunnable = null;
        }
    }

    /**
     * Pops the mole at the given grid position up out of its hole, hiding the
     * previously visible mole first so only one mole is ever shown.
     *
     * @param index grid position 0-8
     */
    private void showMole(int index) {
        if (index < 0 || index >= moles.size()) {
            return;
        }
        hideMole();
        currentMoleIndex = index;
        moles.get(index).setVisible(true);
    }

    /** Pushes the currently visible mole back into its hole. */
    private void hideMole() {
        if (currentMoleIndex >= 0 && currentMoleIndex < moles.size()) {
            moles.get(currentMoleIndex).setVisible(false);
        }
        currentMoleIndex = -1;
    }

    /** Refreshes the score label from {@link #currentScore}. */
    private void updateScoreText() {
        scoreTextView.setText(context.getString(R.string.score_format, currentScore));
    }

    /**
     * Handles a tap on one of the holes: awards a point only when the tapped
     * hole holds the currently visible mole, then hides that mole immediately.
     */
    private void onMoleTapped(Mole mole) {
        if (!isGameRunning || !mole.isVisible() || mole.getIndex() != currentMoleIndex) {
            return;
        }
        currentScore++;
        updateScoreText();
        hideMole();
    }
}
