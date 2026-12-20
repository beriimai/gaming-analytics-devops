

package com.gaming;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldCalculateWinRate() {
        App.Player player = new App.Player("Alpha", 20, 12, 100);

        assertEquals(60.0, player.winRate(), 0.01);
    }

    @Test
    void shouldRankPlayersByPerformanceScore() {
        App.Player alpha = new App.Player("Alpha", 20, 12, 145);
        App.Player charlie = new App.Player("Charlie", 25, 18, 210);

        List<App.Player> ranked =
                App.rankPlayers(List.of(alpha, charlie));

        assertEquals("Charlie", ranked.get(0).name);
        assertEquals("Alpha", ranked.get(1).name);
    }

    @Test
    void shouldDetectSuspiciousActivity() {
        App.Player delta = new App.Player("Delta", 10, 6, 190);

        List<String> alerts =
                App.detectSuspiciousActivity(List.of(delta));

        assertEquals(1, alerts.size());
        assertTrue(alerts.get(0).contains("Delta"));
    }

    @Test
    void shouldNotFlagNormalActivity() {
        App.Player alpha = new App.Player("Alpha", 20, 12, 145);

        List<String> alerts =
                App.detectSuspiciousActivity(List.of(alpha));

        assertTrue(alerts.isEmpty());
    }

    @Test
    void shouldReadValidCsvAndSkipInvalidRecords() throws Exception {
        Path csv = tempDir.resolve("matches.csv");

        Files.writeString(csv,
                "player,matches,wins,kills\n" +
                "Alpha,20,12,145\n" +
                "Bravo,15,20,98\n" +
                "Charlie,25,18,210\n" +
                "Alpha,10,5,50\n");

        List<App.Player> players = App.readPlayers(csv);

        assertEquals(2, players.size());
        assertEquals("Alpha", players.get(0).name);
        assertEquals("Charlie", players.get(1).name);
    }
}
