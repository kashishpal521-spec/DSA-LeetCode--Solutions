class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        Arrays.sort(intervals , (a,b) ->(a[0]-b[0]));
        int prevEnd= intervals[0][1] , removal =0;
        for(int i=1;i<intervals.length;i++){
            if(prevEnd > intervals[i][0]){
                removal += 1;
                prevEnd = Math.min(prevEnd, intervals[i][1]);
            }
            else{
                prevEnd= intervals[i][1];
            }
        }
        return removal;
        
    }
}