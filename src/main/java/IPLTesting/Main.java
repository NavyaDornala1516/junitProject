package IPLTesting;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;



//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main (String[] args) throws IOException {

        File matches = new File("/home/me/Desktop/java-ipl/IPLProject/data/matches.csv");
        File deliveries = new File("/home/me/Desktop/java-ipl/IPLProject/data/deliveries.csv");

        //problem1
        Map<String, Integer> matchesPerYear = MatchesPerYear.NoOfMatches(matches);

        for(Map.Entry<String, Integer> entry: matchesPerYear.entrySet()){
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        //problem2
        Map<String , Map<String, Integer>> MatchesWon = MatchesWonYear.NoOfWons(matches);
        Map<String, Map<String, Integer>> sortedResults2 = new TreeMap<>(MatchesWon);

        for(String year: sortedResults2.keySet()){
            Map<String, Integer> winnersTeam = sortedResults2.get(year);
            System.out.println(year);
            for(Map.Entry<String, Integer> entry : winnersTeam.entrySet()){
                System.out.println(entry.getKey()+" " + entry.getValue());
            }
        }

        //problem3
        Map<String, Integer> extraRunsResult = ExtraRuns.extraRunsPerTeam(matches, deliveries);
        System.out.println(extraRunsResult);

        //problem4
        List<Map.Entry<String, Double>> economicalResults = EconomicalBowler.economical(matches, deliveries);
        for(Map.Entry<String,Double> entry: economicalResults){
            System.out.println(entry.getKey()+ " " + entry.getValue());
        }

        //problem5 total runs scored by the team
        Map<String, Integer> totalscore = TotalRunsScoreByTeam.score(deliveries);
        for(Map.Entry<String, Integer> each : totalscore.entrySet()){
            System.out.println(each.getKey()+ ":" + each.getValue());
        }
    }
}