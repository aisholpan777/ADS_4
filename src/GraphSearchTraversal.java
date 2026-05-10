import java.util.*;

public class GraphSearchTraversal {

    private final Map<String, List<String>> graph = new LinkedHashMap<>();

    public GraphSearchTraversal() {

        graph.put("A", Arrays.asList("C", "B", "D"));
        graph.put("B", Arrays.asList("A", "C", "E", "G"));
        graph.put("C", Arrays.asList("A", "B", "D"));
        graph.put("D", Arrays.asList("C", "A"));
        graph.put("E", Arrays.asList("G", "F", "B"));
        graph.put("F", Arrays.asList("G", "E"));
        graph.put("G", Arrays.asList("F", "B"));
    }


    public void dfs(String start) {
        Set<String> visited = new LinkedHashSet<>();
        System.out.println("--- Task 1: DFS Traversal ---");
        System.out.print("Program Output: ");
        dfsHelper(start, visited);
        System.out.println("\nExpected Output: A C B E G F D");
        System.out.println("Comparison: " + (String.join(" ", visited).equals("A C B E G F D") ? "MATCH" : "MISMATCH"));
        System.out.println();
    }

    private void dfsHelper(String vertex, Set<String> visited) {
        visited.add(vertex);
        System.out.print(vertex + " ");
        for (String neighbor : graph.getOrDefault(vertex, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }


    public void bfs(String start) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.println("--- Task 2: BFS Traversal ---");
        System.out.print("Program Output: ");

        while (!queue.isEmpty()) {
            String vertex = queue.poll();
            System.out.print(vertex + " ");
            for (String neighbor : graph.getOrDefault(vertex, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
        System.out.println("\nExpected Output: A C B D E G F");
        System.out.println("Comparison: " + (String.join(" ", visited).equals("A C B D E G F") ? "MATCH" : "MISMATCH"));
        System.out.println();
    }

    public static void main(String[] args) {
        GraphSearchTraversal app = new GraphSearchTraversal();
        app.dfs("A");
        app.bfs("A");
    }
}
