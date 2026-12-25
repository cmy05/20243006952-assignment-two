package com.example.assignmenttwo;

import java.util.ArrayList;

/**
 * Singleton that keeps the top five scores, highest first.
 *
 * <p>Using a singleton means the table survives while any activity is on the
 * back stack (for example when LeaderboardActivity is opened from
 * PlayerActivity) without needing to pass the whole list between screens.</p>
 */
public class Leaderboard {

    private static final int MAX_LEADERBOARD_SIZE = 5;

    private static Leaderboard leaderboardInstance;

    private final ArrayList<Player> leaderboard;

    /** Private: use {@link #getInstance()}. */
    private Leaderboard() {
        leaderboard = new ArrayList<>();
    }

    /**
     * @return the single Leaderboard instance, creating it on first use
     */
    public static synchronized Leaderboard getInstance() {
        if (leaderboardInstance == null) {
            leaderboardInstance = new Leaderboard();
        }
        return leaderboardInstance;
    }

    /**
     * Adds a player, sorts the table by score (highest first) and drops any
     * entry that falls outside the top five.
     *
     * @param newPlayer the result to record
     */
    public void updateLeaderboard(Player newPlayer) {
        if (newPlayer == null) {
            return;
        }
        leaderboard.add(newPlayer);
        // Java's sort is stable, so an earlier player keeps the higher place
        // when two players finish with the same score.
        leaderboard.sort((first, second) ->
                Integer.compare(second.getPlayerScore(), first.getPlayerScore()));
        while (leaderboard.size() > MAX_LEADERBOARD_SIZE) {
            leaderboard.remove(leaderboard.size() - 1);
        }
    }

    /**
     * @return a copy of the current entries in descending score order
     */
    public ArrayList<Player> getLeaderboard() {
        return new ArrayList<>(leaderboard);
    }
}
