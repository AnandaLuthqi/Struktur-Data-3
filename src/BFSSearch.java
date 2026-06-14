import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;
import java.util.Set;

public class BFSSearch {
    private Map<String, List<String>> adjList = new HashMap<>();

    public BFSSearch() {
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

    public void searchBFS(String start, String target) {
        Set<String> visited = new LinkedHashSet<>();
        Queue<String> queue = new LinkedList<>();

        queue.add(start);
        visited.add(start);

        System.out.println("\nMemulai pencarian BFS untuk target: " + target);
        
        boolean ditemukan = false;

        while (!queue.isEmpty()) {
            String current = queue.poll();
            System.out.println("Mengunjungi Node: " + current);

            if (current.equals(target)) {
                ditemukan = true;
                break;
            }

            for (String neighbor : adjList.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor); 
                }
            }
            System.out.println("Isi Queue saat ini: " + queue);
        }

        if (ditemukan) {
            System.out.println("Target " + target + " BERHASIL ditemukan!");
        } else {
            System.out.println("Target " + target + " tidak ditemukan.");
        }
        System.out.println("Jalur penelusuran BFS: " + visited);
    }

    public static class Main {
        public static void main(String[] args) {
            BFSSearch bfs = new BFSSearch();
            Scanner scanner = new Scanner(System.in);
            
            System.out.print("Masukkan node target yang ingin dicari dengan BFS (a0 - a9): ");
            String inputTarget = scanner.nextLine().trim();
            
            bfs.searchBFS("a0", inputTarget);
            scanner.close();
        }
    }
}