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
        intervals.sort((a,b)->a.start-b.start);
        PriorityQueue<Interval> pq = new PriorityQueue<>((a,b)->a.end-b.end);
        int size = 0;
        for(Interval intv:intervals){
            while(!pq.isEmpty() && pq.peek().end<=intv.start){
                pq.poll();
            }
            pq.add(intv);
            if(size<pq.size())size = pq.size();
        }
        return size;
    }
}
