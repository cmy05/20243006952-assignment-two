package com.example.assignmenttwo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Local JVM unit tests for the leaderboard rules (sorting, trimming and
 * defensive copying). Drawable is never touched, so the tests do not need an
 * Android device or emulator.
 */
public class LeaderboardTest {

    @Before
    public void resetSingleton() throws Exception {
        // Each test starts with a fresh singleton so tests stay independent.
        Field instanceField = Leaderboard.class.getDeclaredField("leaderboardInstance");
        instanceField.setAccessible(true);
        instanceField.set(null, null);
    }

    private static Player player(String name, int score) {
        return new Player(name, null, score);
    }

    private static List<String> names(ArrayList<Player> board) {
        List<String> result = new ArrayList<>();
        for (Player player : board) {
            result.add(player.getPlayerName());
        }
        return result;
    }

    @Test
    public void updateLeaderboard_sortsHighestScoreFirst() {
        Leaderboard board = Leaderboard.getInstance();
        board.updateLeaderboard(player("Alice", 3));
        board.updateLeaderboard(player("Bob", 10));
        board.updateLeaderboard(player("Cara", 7));

        assertEquals(Arrays.asList("Bob", "Cara", "Alice"), names(board.getLeaderboard()));
    }

    @Test
    public void updateLeaderboard_keepsOnlyTopFive() {
        Leaderboard board = Leaderboard.getInstance();
        board.updateLeaderboard(player("A", 5));
        board.updateLeaderboard(player("B", 1));
        board.updateLeaderboard(player("C", 9));
        board.updateLeaderboard(player("D", 3));
        board.updateLeaderboard(player("E", 7));
        board.updateLeaderboard(player("F", 8));

        ArrayList<Player> result = board.getLeaderboard();
        assertEquals(5, result.size());
        assertEquals(Arrays.asList("C", "F", "E", "A", "D"), names(result));
    }

    @Test
    public void updateLeaderboard_equalScoresKeepEarlierPlayerAhead() {
        Leaderboard board = Leaderboard.getInstance();
        board.updateLeaderboard(player("First", 4));
        board.updateLeaderboard(player("Second", 4));

        assertEquals(Arrays.asList("First", "Second"), names(board.getLeaderboard()));
    }

    @Test
    public void getLeaderboard_returnsDefensiveCopy() {
        Leaderboard board = Leaderboard.getInstance();
        board.updateLeaderboard(player("Alice", 6));

        ArrayList<Player> copy = board.getLeaderboard();
        copy.clear();

        assertEquals(1, board.getLeaderboard().size());
    }

    @Test
    public void getInstance_returnsSameSingleton() {
        assertSame(Leaderboard.getInstance(), Leaderboard.getInstance());
    }

    @Test
    public void player_storesNameAvatarAndScore() {
        Player player = new Player("Judy", null, 16);
        assertEquals("Judy", player.getPlayerName());
        assertEquals(16, player.getPlayerScore());
        assertNull(player.getPlayerAvatar());
    }
}
