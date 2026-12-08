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
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals.size() == 0){
            return 0;
        }
        int maxRooms = 1;
        Collections.sort(intervals, (interval1, interval2) -> interval1.start - interval2.start);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(intervals.get(0).end);
        for(int idx = 1; idx < intervals.size(); idx++){
            while(!minHeap.isEmpty() && minHeap.peek() <= intervals.get(idx).start){
                minHeap.poll();
            }
            minHeap.add(intervals.get(idx).end);
            maxRooms = Math.max(maxRooms, minHeap.size());
        }
        return maxRooms;
    }
}
