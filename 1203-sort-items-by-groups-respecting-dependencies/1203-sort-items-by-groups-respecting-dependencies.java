import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        int totalGroups = m;

        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = totalGroups++;
            }
        }

        List<Integer>[] groupGraph = new ArrayList[totalGroups];
        List<Integer>[] itemGraph = new ArrayList[n];
        List<Integer>[] groupItems = new ArrayList[totalGroups];

        for (int i = 0; i < totalGroups; i++) {
            groupGraph[i] = new ArrayList<>();
            groupItems[i] = new ArrayList<>();
        }

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
            groupItems[group[i]].add(i);
        }

        int[] groupDegree = new int[totalGroups];
        int[] itemDegree = new int[n];

        for (int i = 0; i < n; i++) {
            for (int prev : beforeItems.get(i)) {
                if (group[i] == group[prev]) {
                    itemGraph[prev].add(i);
                    itemDegree[i]++;
                } else {
                    groupGraph[group[prev]].add(group[i]);
                    groupDegree[group[i]]++;
                }
            }
        }

        List<Integer> groups = new ArrayList<>();

        for (int i = 0; i < totalGroups; i++) {
            groups.add(i);
        }

        List<Integer> groupOrder = topoSort(
            groups, groupGraph, groupDegree
        );

        if (groupOrder.size() != totalGroups) {
            return new int[0];
        }

        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            List<Integer> itemOrder = topoSort(
                groupItems[g], itemGraph, itemDegree
            );

            if (itemOrder.size() != groupItems[g].size()) {
                return new int[0];
            }

            for (int item : itemOrder) {
                result[index++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(
        List<Integer> nodes,
        List<Integer>[] graph,
        int[] degree
    ) {
        Queue<Integer> queue = new LinkedList<>();

        for (int node : nodes) {
            if (degree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> result = new ArrayList<>();

        while (!queue.isEmpty()) {
            int u = queue.poll();
            result.add(u);

            for (int v : graph[u]) {
                degree[v]--;

                if (degree[v] == 0) {
                    queue.offer(v);
                }
            }
        }

        return result;
    }
}