class Solution {
    private record Group(long value, int count) {}  

    public long subArrayRanges(int[] nums) {
        long ans = 0, cur = 0;
        Deque<Group> highs = new ArrayDeque<>(), lows = new ArrayDeque<>();
        for (long x : nums) {
            int cnt = 1;
            while (!highs.isEmpty() && highs.peek().value() <= x) {
                Group g = highs.pop();
                cur += (x - g.value()) * g.count(); 
                cnt += g.count();
            }
            highs.push(new Group(x, cnt));

            cnt = 1;
            while (!lows.isEmpty() && lows.peek().value() >= x) {
                Group g = lows.pop();
                cur += (g.value() - x) * g.count();  
                cnt += g.count();
            }
            lows.push(new Group(x, cnt));

            ans += cur;
        }

        return ans;
    }
}