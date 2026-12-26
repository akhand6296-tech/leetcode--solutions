import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> result = new ArrayList<>();

        int n = intervals.length;
        int i = 0;

        // Add intervals before newInterval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i]);
            i++;
        }

        // Start merging
        int start = newInterval[0];
        int end = newInterval[1];

        while (i < n && intervals[i][0] <= end) {

            int currentStart = intervals[i][0];
            int currentEnd = intervals[i][1];

            start = Math.min(start, currentStart);
            end = Math.max(end, currentEnd);

            i++;
        }

        result.add(new int[]{start, end});

        // Add remaining intervals
        while (i < n) {
            result.add(intervals[i]);
            i++;
        }

        return result.toArray(new int[result.size()][]);
    }
}
