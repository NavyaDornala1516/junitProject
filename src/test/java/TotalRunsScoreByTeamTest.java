
import IPLTesting.ExtraRuns;
import IPLTesting.TotalRunsScoreByTeam;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.TreeMap;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class TotalRunsScoreByTeamTest {
    @Test
    public void totalRuns() throws IOException {
        File matches = new File("/home/me/Desktop/java-ipl/IPLProject/data/matches.csv");
        File deliveries = new File("/home/me/Desktop/java-ipl/IPLProject/data/deliveries.csv");

        Map<String, Integer> extraRunsResult = ExtraRuns.extraRunsPerTeam(matches, deliveries);

        assertEquals(98, extraRunsResult.get("Gujarat Lions"));
        assertEquals(100, extraRunsResult.get("Kings XI Punjab"));
    }
}