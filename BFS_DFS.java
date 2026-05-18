import java.util.*;

public class BFS_DFS {
    static Map<String, List<String>> graph = new HashMap<>();
    static Set<String> visited = new HashSet<>();

    static void dfs(String node) {
        if (!visited.contains(node)) {
            System.out.print(node + " ");
            visited.add(node);

            for (String n : graph.get(node))
                dfs(n);
        }
    }

    static void bfs(String start) {
        Queue<String> q = new LinkedList<>();
        Set<String> visit = new HashSet<>();

        q.add(start);

        while (!q.isEmpty()) {
            String node = q.poll();

            if (!visit.contains(node)) {
                System.out.print(node + " ");
                visit.add(node);

                for (String n : graph.get(node))
                    q.add(n);
            }
        }
    }

    public static void main(String[] args) {
        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D", "E"));
        graph.put("C", Arrays.asList("F"));
        graph.put("D", new ArrayList<>());
        graph.put("E", new ArrayList<>());
        graph.put("F", new ArrayList<>());

        System.out.println("DFS:");
        dfs("A");

        System.out.println("\nBFS:");
        bfs("A");
    }
}