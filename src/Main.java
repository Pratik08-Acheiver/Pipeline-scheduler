import java.util.HashMap;
import java.util.Map;

public class Main {
    static boolean hasConflict(String task, int slot, Map<String, Integer> assignment, ConflictGraph graph) {

        for (String neighbor : graph.getNeighbors(task) ) {
                if (assignment.containsKey(neighbor)
                    && assignment.get(neighbor) == slot) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        ConflictGraph graph = new ConflictGraph();

        graph.addConflict("T1", "T2");
        graph.addConflict("T1", "T3");
        graph.addConflict("T2", "T4");

        Map<String, Integer> assignment = new HashMap<>();

        assignment.put("T1", 1);

        System.out.println(hasConflict("T2", 1, assignment, graph));
        System.out.println(hasConflict("T2", 2, assignment, graph));
        System.out.println(hasConflict("T4", 1, assignment, graph));
    }
}