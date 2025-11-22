import java.util.*;

public class AlgoritmaBFS {
    private Map<String, List<String>> graph;

    public AlgoritmaBFS() {
        graph = new HashMap<>();
        // Inisialisasi graf dengan node baru
        graph.put("78", Arrays.asList("50", "25"));
        graph.put("50", Arrays.asList("78", "38", "87"));
        graph.put("25", Arrays.asList("78", "55"));
        graph.put("38", Arrays.asList("50", "91"));
        graph.put("87", Arrays.asList("50", "05"));
        graph.put("55", Arrays.asList("25"));
        graph.put("91", Arrays.asList("38"));
        graph.put("05", Arrays.asList("87"));
    }

    // Fungsi BFS untuk mencari target
    public List<String> bfs(String start, String target) {
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        Map<String, String> parent = new HashMap<>(); // Untuk melacak path

        queue.add(start);
        visited.add(start);
        parent.put(start, null);

        while (!queue.isEmpty()) {
            String current = queue.poll();

            if (current.equals(target)) {
                // Rekonstruksi path
                List<String> path = new ArrayList<>();
                for (String at = target; at != null; at = parent.get(at)) {
                    path.add(at);
                }
                Collections.reverse(path);
                return path;
            }

            for (String neighbor : graph.getOrDefault(current, new ArrayList<>())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    parent.put(neighbor, current);
                }
            }
        }
        return null; // Tidak ditemukan
    }

    public static void main(String[] args) {
        AlgoritmaBFS search = new AlgoritmaBFS();
        String start = "78";
        String target = "05";
        List<String> path = search.bfs(start, target);

        if (path != null) {
            System.out.println("Path ditemukan: " + path);
        } else {
            System.out.println("Path tidak ditemukan.");
        }
    }
}
