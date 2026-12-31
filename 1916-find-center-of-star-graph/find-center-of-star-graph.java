import java.util.HashMap;
import java.util.Map;

class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> counter = new HashMap<>();
        int targetConnections = edges.length; // In a valid star graph, edges.length == n - 1

        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            int uCount = counter.getOrDefault(u, 0) + 1;
            int vCount = counter.getOrDefault(v, 0) + 1;

            if (uCount == targetConnections) {
                return u;
            }
            if (vCount == targetConnections) {
                return v;
            }

            counter.put(u, uCount);
            counter.put(v, vCount);
        }

        return -1;
    }
}