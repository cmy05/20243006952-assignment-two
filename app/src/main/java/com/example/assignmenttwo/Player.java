package com.example.assignmenttwo;

import android.graphics.drawable.Drawable;

/**
 * Immutable record of one player's result, stored in the {@link Leaderboard}.
 */
public class Player {

    private final String playerName;
    private final Drawable playerAvatar;
    private final int playerScore;

    /**
     * @param name   the name entered on the player screen
     * @param avatar drawable for the chosen avatar colour
     * @param score  final score achieved in the game
     */
    public Player(String name, Drawable avatar, int score) {
        this.playerName = name;
        this.playerAvatar = avatar;
        this.playerScore = score;
    }

    /** @return the player's name */
    public String getPlayerName() {
        return playerName;
    }

    /** @return the drawable shown next to the score */
    public Drawable getPlayerAvatar() {
        return playerAvatar;
    }

    /** @return the player's final score */
    public int getPlayerScore() {
        return playerScore;
    }
}
