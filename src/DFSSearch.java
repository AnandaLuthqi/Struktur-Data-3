import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.Stack;

public class DFSSearch {
    private Map<String, List<String>> adjList = new HashMap<>();

    public DFSSearch() {
        adjList.put("a0", Arrays.asList("a1", "a2"));
        adjList.put("a1", Arrays.asList("a3", "a4"));
        adjList.put("a2", Arrays.asList("a5", "a6"));
        adjList.put("a3", Arrays.asList("a7", "a8"));
        adjList.put("a4", Arrays.asList("a9"));
        adjList.put("a5", new ArrayList<>());
        adjList.put("a6", new ArrayList<>());
        adjList.put("a7", new ArrayList<>());
        adjList.put("a8", new ArrayList<>());
        adjList.put("a9", new ArrayList<>());
    }

    public void searchDFS(String start, String target) {
        Set<String> visited = new LinkedHashSet<>(); 
        Stack<String> stack = new Stack<>();

        stack.push(start);
        System.out.println("\nMemulai pencarian DFS untuk target: " + target);

        boolean ditemukan = false;

        while (!stack.isEmpty()) {
            String current = stack.pop();

            if (!visited.contains(current)) {
                visited.add(current);
                System.out.println("Mengunjungi Node: " + current);

                if (current.equals(target)) {
                    ditemukan = true;
                    break;
                }

                List<String> neighbors = adjList.get(current);
                for (int i = neighbors.size() - 1; i >= 0; i--) {
                    String neighbor = neighbors.get(i);
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
                System.out.println("Isi Stack saat ini: " + stack);
            }
        }

        if (ditemukan) {
            System.out.println("Target " + target + " BERHASIL ditemukan!");
        } else {
            System.out.println("Target " + target + " tidak ditemukan.");
        }
        System.out.println("Jalur penelusuran DFS: " + visited);
    }

    public static class Main {
        public static void main(String[] args) {
            DFSSearch dfs = new DFSSearch();
            Scanner scanner = new Scanner(System.in);
            
            System.out.print("Masukkan node target yang ingin dicari dengan DFS (a0 - a9): ");
            String inputTarget = scanner.nextLine().trim();
            
            dfs.searchDFS("a0", inputTarget);
            scanner.close();
        }
    }
}
