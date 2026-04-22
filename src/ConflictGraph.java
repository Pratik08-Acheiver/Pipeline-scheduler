import java.util.*;

class ConflictGraph {
    private final Map<String, Set<String>> graph = new HashMap<>();

    public void addTask(String task) {
        graph.putIfAbsent(task, new HashSet<>());
    }

    public void addConflict(String t1, String t2) {
        addTask(t1);
        addTask(t2);

        graph.get(t1).add(t2);
        graph.get(t2).add(t1);
    }

    public Set<String> getNeighbors(String task) {
        return graph.getOrDefault(task, Collections.emptySet());
    }
}