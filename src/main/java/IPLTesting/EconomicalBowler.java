package IPLTesting;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class EconomicalBowler {
    public static List<Map.Entry<String, Double>> economical(File matches, File deliveries) throws FileNotFoundException {

        if(!matches.exists()){
            throw new FileNotFoundException("File not Found");
        }

        Set<String> matchId = new HashSet<>();
        Scanner sc = new Scanner(matches);

        int counter=0;
        while(sc.hasNextLine()){
            counter++;
            String line = sc.nextLine();

            if(counter == 1 && line.contains("match_id")){
                continue;
            }

            String[] fields = line.split(",");
            String season = fields[1];
            String ID = fields[0];
            if(season.equals("2015")){
                matchId.add(ID);
            }
        }
        sc.close();

        Map<String, Integer> runsConceded = new HashMap<>();
        Map<String, Integer> legalBalls = new HashMap<>();

        if(!deliveries.exists()){
            throw new FileNotFoundException("File not Found");
        }
        Scanner deliveriesData = new Scanner(deliveries);
        int counterRows = 0;

        while(deliveriesData.hasNextLine()){
            String deliveriesRow = deliveriesData.nextLine();
            counterRows++;

            // Skip header only on the first linex
            if(counterRows == 1 && deliveriesRow.contains("match_id")){
                continue;
            }

            String[] deliveriesFields = deliveriesRow.split(",");
            String deliveriesMatchId = deliveriesFields[0];

            if(!matchId.contains(deliveriesMatchId)){
                continue;
            }

            String bowler = deliveriesFields[8];
            int totalRuns = Integer.parseInt(deliveriesFields[17]);
            int byeRuns = Integer.parseInt(deliveriesFields[11]);
            int legByeRuns = Integer.parseInt(deliveriesFields[12]);
            int wideRuns = Integer.parseInt(deliveriesFields[10]);
            int noBallsRuns = Integer.parseInt(deliveriesFields[13]);

            int runs = totalRuns-byeRuns-legByeRuns;

            runsConceded.put(bowler, runsConceded.getOrDefault(bowler, 0) +runs);

            if(wideRuns == 0 & noBallsRuns == 0){
                legalBalls.put(bowler, legalBalls.getOrDefault(bowler, 0) +1);
            }
        }
        deliveriesData.close();

        Map<String, Double> economyRates = new HashMap<>();
        for(String bowler: runsConceded.keySet()){
            int balls = legalBalls.getOrDefault(bowler, 0);
            if(balls == 0){
                continue;
            }

            int runs = runsConceded.get(bowler);
            double economy = (runs/(double) balls) * 6.0;
            economyRates.put(bowler, economy);
        }

        List<Map.Entry<String, Double>> sortedEconomy = new ArrayList<>(economyRates.entrySet());
        sortedEconomy.sort(Map.Entry.comparingByValue());



        return sortedEconomy;
    }


}
