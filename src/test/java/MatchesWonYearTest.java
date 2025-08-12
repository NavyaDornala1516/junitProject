import IPLTesting.MatchesWonYear;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class MatchesWonYearTest {
    @Test
    public void testMatchesWon() throws IOException {
        File matches = new File("/home/me/Desktop/java-ipl/IPLProject/data/matches.csv");
        File deliveries = new File("/home/me/Desktop/java-ipl/IPLProject/data/deliveries.csv");

        //problem2
        Map<String , Map<String, Integer>> MatchesWon = MatchesWonYear.NoOfWons(matches);

        assertEquals(4, MatchesWon.get("2012").get("Pune Warriors"));
        assertEquals(11, MatchesWon.get("2016").get("Sunrisers Hyderabad"));
    }
}