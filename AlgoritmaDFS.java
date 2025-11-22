import java.util.*;

public class AlgoritmaDFS {
    private Map<String, List<String>> graph;

    public AlgoritmaDFS() {
        // Inisialisasi graf
        graph = new HashMap<>();  // Tambahkan inisialisasi HashMap agar tidak null
        graph.put("78", Arrays.asList("50", "25"));
        graph.put("50", Arrays.asList("78", "38", "87"));
        graph.put("25", Arrays.asList("78", "55"));
        graph.put("38", Arrays.asList("50", "91"));
        graph.put("87", Arrays.asList("50", "05"));
        graph.put("55", Arrays.asList("25"));
        graph.put("91", Arrays.asList("38"));
        graph.put("05", Arrays.asList("87"));
    }

    // Fungsi DFS rekursif untuk mencari target
    public boolean dfs(String current, String target, Set<String> visited, List<String> path) {
        visited.add(current);
        path.add(current);

        if (current.equals(target)) {
            return true; // Ditemukan
        }

        for (String neighbor : graph.getOrDefault(current, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                if (dfs(neighbor, target, visited, path)) {
                    return true;
                }
            }
        }

        path.remove(path.size() - 1); // Backtrack
        return false;
    }

    public static void main(String[] args) {
        AlgoritmaDFS search = new AlgoritmaDFS();
        String start = "78";
        String target = "05"; // "angka n" diinterpretasikan sebagai node target "05"
        Set<String> visited = new HashSet<>();
        List<String> path = new ArrayList<>();

        if (search.dfs(start, target, visited, path)) {
            System.out.println("Path ditemukan: " + path);
        } else {
            System.out.println("Path tidak ditemukan.");
        }
    }
}
