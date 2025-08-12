package IPLTesting;

import java.io.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ExtraRuns {
    public static Map<String, Integer> extraRunsPerTeam(File matches, File deliveries) throws IOException{
        Set<String> matchid2016 = new HashSet<>();
        if(!matches.exists()){
            throw new IOException("File not Found");
        }
        try( BufferedReader reader = new BufferedReader(new FileReader(matches))) {



            String line;
            int counter =0;

            while (( line = reader.readLine()) != null) {
                counter++;

                // Skip header only on the first line
                if (counter == 1 && line.contains("season")) {
                    continue;
                }

                String[] field = line.split(",");
                String season = field[1];
                String ID = field[0];

                if (season.equals("2016")) {
                    matchid2016.add(ID);
                }
            }
        }
        catch( IOException e){
            System.out.println(e.getMessage());
        }

        Map<String, Integer> extraRunsPerTeam = new HashMap<>();

        if (!deliveries.exists()) {
            throw new FileNotFoundException("File not Found");
        }

        try( BufferedReader reader = new BufferedReader(new FileReader(deliveries))){

            int countDeliveriesRows = 0;
            String DeliveriesRow;

            while ((DeliveriesRow = reader.readLine()) != null) {
                countDeliveriesRows++;

                if (countDeliveriesRows == 1 && DeliveriesRow.contains("match_id")) {
                    continue;
                }

                String[] deliveriesFields = DeliveriesRow.split(",");
                String matchId = deliveriesFields[0].trim();

                if (matchid2016.contains(matchId)) {
                    String bowlingTeam = deliveriesFields[3].trim();
                    int extraRunsScore = Integer.parseInt(deliveriesFields[16].trim());

                    extraRunsPerTeam.put(bowlingTeam, extraRunsPerTeam.getOrDefault(bowlingTeam, 0) + extraRunsScore);

                }
            }
        }
        catch( IOException e){
            System.out.println(e.getMessage());
        }

        return extraRunsPerTeam;
    }
}
