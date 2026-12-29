class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[][] rows = new int[n][3];
        for(int i = 0; i < n; i++){
            rows[i] = new int[]{tasks[i][0], tasks[i][1], i};
        }

        Arrays.sort(rows, (a, b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {if(a[1] != b[1]) return Integer.compare(a[1], b[1]);
        return Integer.compare(a[2], b[2]);
        });

        long time = 0;
        int i = 0;
        int k = 0;
        int[] res = new int[n];

        while(k < n){
            if (pq.isEmpty() && time < rows[i][0]) time = rows[i][0];

            while (i < n && rows[i][0] <= time) pq.offer(rows[i++]);

            int[] task = pq.poll();
            res[k++] = task[2];
            time += task[1];
        }
        return res;
    }
}