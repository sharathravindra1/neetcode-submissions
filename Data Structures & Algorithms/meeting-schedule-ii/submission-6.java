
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
    public int minMeetingRooms(List<Interval> intervals) {if (intervals.isEmpty()) {
            return 0;
        }

        Collections.sort(intervals, new Comparator<Interval>() {
            @Override
            public int compare(Interval o1, Interval o2) {
                return Integer.compare(o1.start, o2.start);
            }
        });

        PriorityQueue<Integer> endTimes = new PriorityQueue<>();

        for (Interval meeting : intervals) {
            if (!endTimes.isEmpty() && endTimes.peek() <= meeting.start) {
                endTimes.poll();
            }
            endTimes.add(meeting.end);
        }

        return endTimes.size();
    }
}
