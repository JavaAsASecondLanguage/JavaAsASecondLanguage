package io.github.javaasasecondlanguage.homework01.mergeintervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class IntervalsMerger {
    /**
     * Given array of intervals, merge overlapping
     * intervals and sort them by start in ascending order
     * Interval is defined as [start, end] where start < end
     * <p>
     * Examples:
     * [[1,3][2,4][5,6]] -> [[1,4][5,6]]
     * [[1,2][2,3]] -> [[1,3]]
     * [[1,4][2,3]] -> [[1,4]]
     * [[5,6][1,2]] -> [[1,2][5,6]]
     *
     * @param intervals is a nullable array of pairs [start, end]
     * @return merged intervals
     * @throws IllegalArgumentException if intervals is null
     */
    public int[][] merge(int[][] intervals) {
        if (intervals == null) {
            throw new IllegalArgumentException("Intervals cannot be null");
        }
        if (intervals.length == 0) {
            return new int[][]{};
        }
        ArrayList<ArrayList<Integer>> mergedIntervals = new ArrayList<>();

        Arrays.sort(
                intervals,
                new Comparator<int[]>() {
                    @Override
                    public int compare(int[] a, int[] b) {
                        int firstCompare = Integer.compare(a[0], b[0]);
                        if (firstCompare != 0) {
                            return firstCompare;
                        } else {
                            return Integer.compare(a[1], b[1]);
                        }
                    }
                }
        );

        int left;
        int right;
        int currLeft = intervals[0][0];
        int currRight = intervals[0][1];
        for (int[] interval : intervals) {
            left = interval[0];
            right = interval[1];
            if (left <= currRight && left >= currLeft) {
                currRight = Math.max(currRight, right);
            } else {
                mergedIntervals.add(new ArrayList<>(Arrays.asList(currLeft, currRight)));
                currLeft = left;
                currRight = right;
            }

        }
        mergedIntervals.add(new ArrayList<>(Arrays.asList(currLeft, currRight)));

        int[][] answer = new int[mergedIntervals.size()][2];
        for (int i = 0; i < mergedIntervals.size(); i++) {
            answer[i][0] = mergedIntervals.get(i).get(0);
            answer[i][1] = mergedIntervals.get(i).get(1);
        }

        return answer;
    }
}
