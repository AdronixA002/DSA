import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Solution223 {
    public List<Integer> sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for (int i = 0; i < n; i++)
            if (group[i] < 0)
                group[i] = m + i;  // an item without a group is its own group
        List<List<Integer>> beforeGroups = new ArrayList<>();  // the groups that must come before each group
        for (int g = 0; g < m + n; g++)
            beforeGroups.add(new ArrayList<>());
        for (int i = 0; i < n; i++)
            for (int j : beforeItems.get(i))
                if (group[j] != group[i])
                    beforeGroups.get(group[i]).add(group[j]);

        List<Integer> items = toposort(beforeItems), groups = toposort(beforeGroups);
        if (items.isEmpty() || groups.isEmpty())
            return List.of();
        int[] rank = new int[m + n];
        for (int r = 0; r < m + n; r++)
            rank[groups.get(r)] = r;
        items.sort(Comparator.comparingInt(i -> rank[group[i]]));  // stable: the items of a group keep their order
        return items;
    }

    private List<Integer> toposort(List<List<Integer>> before) {  // before.get(v): everything that must come before v
        int n = before.size();
        List<List<Integer>> after = new ArrayList<>();  // after.get(u): everything that waits for u
        for (int v = 0; v < n; v++)
            after.add(new ArrayList<>());
        int[] need = new int[n];  // need[v]: how many v still waits for
        List<Integer> ready = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            need[v] = before.get(v).size();
            for (int u : before.get(v))
                after.get(u).add(v);
            if (need[v] == 0)
                ready.add(v);
        }
        for (int k = 0; k < ready.size(); k++)  // the list grows while we walk it
            for (int v : after.get(ready.get(k)))
                if (--need[v] == 0)
                    ready.add(v);
        return ready.size() == n ? ready : List.of();  // a cycle leaves somebody waiting
    }
}



/*  1203. Sort Items by Groups Respecting Dependencies

There are n items each belonging to zero or one of m groups where group[i] is the group that the i-th item belongs to and it's equal to -1 if the i-th item belongs to no group. The items and the groups are zero indexed. A group can have no item belonging to it.

Return a sorted list of the items such that:

The items that belong to the same group are next to each other in the sorted list.
There are some relations between these items where beforeItems[i] is a list containing all the items that should come before the i-th item in the sorted array (to the left of the i-th item).
Return any solution if there is more than one solution and return an empty list if there is no solution.

 

Example 1:



Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3,6],[],[],[]]
Output: [6,3,4,1,5,2,0,7]
Example 2:

Input: n = 8, m = 2, group = [-1,-1,1,0,0,1,0,-1], beforeItems = [[],[6],[5],[6],[3],[],[4],[]]
Output: []
Explanation: This is the same as example 1 except that 4 needs to be before 6 in the sorted list.
 

Constraints:

1 <= m <= n <= 3 * 104
group.length == beforeItems.length == n
-1 <= group[i] <= m - 1
0 <= beforeItems[i].length <= n - 1
0 <= beforeItems[i][j] <= n - 1
i != beforeItems[i][j]
beforeItems[i] does not contain duplicates elements. */