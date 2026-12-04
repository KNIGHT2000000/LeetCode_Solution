

import java.util.*;

class Solution {
    public int magnificentSets(int n, int[][] edges) {
        // 1. Build the undirected adjacency list (1-indexed nodes)
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }

        // 2. Check if the entire graph is bipartite (no odd-length cycles)
        // color[i]: 0 = unvisited, 1 = group A, -1 = group B
        int[] color = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            if (color[i] == 0) {
                if (!isBipartite(i, adj, color)) {
                    return -1; // Odd cycle detected -> impossible to satisfy |y - x| = 1
                }
            }
        }

        // 3. Compute the maximum BFS depth (number of levels) starting from each node
        int[] maxDepthFromNode = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            maxDepthFromNode[i] = getBfsDepth(i, n, adj);
        }

        // 4. Find each connected component and sum the best BFS depth per component
        boolean[] visited = new boolean[n + 1];
        int totalMaxGroups = 0;

        for (int i = 1; i <= n; i++) {
            if (!visited[i]) {
                totalMaxGroups += getMaxGroupsInComponent(i, adj, visited, maxDepthFromNode);
            }
        }

        return totalMaxGroups;
    }

    // Standard BFS 2-coloring to verify no odd cycles exist in a component
    private boolean isBipartite(int start, List<List<Integer>> adj, int[] color) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        color[start] = 1;

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            for (int neighbor : adj.get(curr)) {
                if (color[neighbor] == 0) {
                    color[neighbor] = -color[curr];
                    queue.offer(neighbor);
                } else if (color[neighbor] == color[curr]) {
                    // Two adjacent nodes received the same parity -> odd cycle
                    return false;
                }
            }
        }
        return true;
    }

    // Runs level-order BFS from 'start' and returns total layers (groups) formed
    private int getBfsDepth(int start, int n, List<List<Integer>> adj) {
        boolean[] visited = new boolean[n + 1];
        Queue<Integer> queue = new LinkedList<>();
        
        queue.offer(start);
        visited[start] = true;
        int levels = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();
            levels++; // Each BFS wave corresponds to a new group index
            for (int i = 0; i < size; i++) {
                int curr = queue.poll();
                for (int neighbor : adj.get(curr)) {
                    if (!visited[neighbor]) {
                        visited[neighbor] = true;
                        queue.offer(neighbor);
                    }
                }
            }
        }
        return levels;
    }

    // Traverses a connected component to pick the highest BFS depth among all its nodes
    private int getMaxGroupsInComponent(int start, List<List<Integer>> adj, boolean[] visited, int[] maxDepthFromNode) {
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(start);
        visited[start] = true;
        int bestForComponent = maxDepthFromNode[start];

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            bestForComponent = Math.max(bestForComponent, maxDepthFromNode[curr]);

            for (int neighbor : adj.get(curr)) {
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    queue.offer(neighbor);
                }
            }
        }
        return bestForComponent;
    }
}