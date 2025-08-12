
import IPLTesting.MatchesPerYear;
import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MatchesPerYearTest {
    @Test
    public void testMatchesPerYear() throws IOException {
        File matches = new File("/home/me/Desktop/java-ipl/IPLProject/data/matches.csv");
        File deliveries = new File("/home/me/Desktop/java-ipl/IPLProject/data/deliveries.csv");

        //problem1
        Map<String, Integer> matchesPerYear = MatchesPerYear.NoOfMatches(matches);

        assertEquals(59, matchesPerYear.get("2017"));
        assertEquals(58, matchesPerYear.get("2008"));

        // Check key existence
        assertTrue(matchesPerYear.containsKey("2016"));

        // Check value not null
        assertNotNull(matchesPerYear.get("2015"));
    }
}