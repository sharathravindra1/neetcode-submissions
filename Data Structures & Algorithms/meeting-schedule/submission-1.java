/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
intervals.sort((a, b) -> Integer.compare(a.start, b.start));

        for (int i = 1; i < intervals.size(); i++) {
            Interval currentInterval = intervals.get(i);
            Interval previousInterval = intervals.get(i - 1);

            int previousIntervalEnd = previousInterval.end;
            int currentIntervalStart = currentInterval.start;

            if (previousIntervalEnd > currentIntervalStart) {
                return false;
            }
        }

        return true;
    }
}
