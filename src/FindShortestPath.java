import java.util.*;

class RoadEdge {
    String destinationCity;
    int roadDistance;

    public RoadEdge(String destinationCity, int roadDistance) {
        this.destinationCity = destinationCity;
        this.roadDistance = roadDistance;
    }
}

public class FindShortestPath {

    private final Map<String, List<RoadEdge>> roadNetwork = new HashMap<>();

    public FindShortestPath() {

        roadNetwork.put("Edinburgh", Arrays.asList(
                new RoadEdge("Stirling", 50),
                new RoadEdge("Glasgow", 70),
                new RoadEdge("Perth", 100)
        ));

        roadNetwork.put("Stirling", Arrays.asList(
                new RoadEdge("Edinburgh", 50),
                new RoadEdge("Glasgow", 50),
                new RoadEdge("Perth", 40)
        ));

        roadNetwork.put("Glasgow", Arrays.asList(
                new RoadEdge("Edinburgh", 70),
                new RoadEdge("Stirling", 50)
        ));

        roadNetwork.put("Perth", Arrays.asList(
                new RoadEdge("Stirling", 40),
                new RoadEdge("Edinburgh", 100),
                new RoadEdge("Dundee", 60)
        ));

        roadNetwork.put("Dundee", Arrays.asList(
                new RoadEdge("Perth", 60)
        ));
    }

    public void findShortestPath(String startCity, String endCity) {

        Map<String, Integer> cityDistance = new HashMap<>();
        Map<String, String> previousCity = new HashMap<>();

        for (String city : roadNetwork.keySet()) {
            cityDistance.put(city, Integer.MAX_VALUE);
        }

        cityDistance.put(startCity, 0);

        PriorityQueue<String> queue =
                new PriorityQueue<>(Comparator.comparingInt(cityDistance::get));

        queue.add(startCity);

        while (!queue.isEmpty()) {

            String currentCity = queue.poll();

            for (RoadEdge edge : roadNetwork.get(currentCity)) {

                int newDistance =
                        cityDistance.get(currentCity) + edge.roadDistance;

                if (newDistance < cityDistance.get(edge.destinationCity)) {

                    cityDistance.put(edge.destinationCity, newDistance);
                    previousCity.put(edge.destinationCity, currentCity);

                    queue.add(edge.destinationCity);
                }
            }
        }

        List<String> shortestPath = new ArrayList<>();

        String current = endCity;

        while (current != null) {
            shortestPath.add(current);
            current = previousCity.get(current);
        }

        Collections.reverse(shortestPath);

        System.out.println("Shortest Path: " + String.join(" -> ", shortestPath));
        System.out.println("Total Distance: " + cityDistance.get(endCity));
    }

    public static void main(String[] args) {

        FindShortestPath solver = new FindShortestPath();
        solver.findShortestPath("Edinburgh", "Dundee");
    }
}