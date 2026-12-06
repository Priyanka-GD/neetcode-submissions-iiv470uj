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
        if(intervals.size() == 0){
            return true;
        }
        Collections.sort(intervals, 
            (interval1, interval2) -> interval1.start - interval2.start);
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.add(intervals.get(0).end);
        for(int idx = 1; idx < intervals.size(); idx++){
            Interval interval = intervals.get(idx);
            if(!minHeap.isEmpty() && minHeap.peek() <= interval.start){
                minHeap.poll();
                minHeap.add(interval.end);
            }else{
                return false;
            }
        }
        return true;
    }
}
