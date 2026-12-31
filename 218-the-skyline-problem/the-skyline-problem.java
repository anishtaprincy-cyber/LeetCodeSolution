class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {

        List<int[]> events = new ArrayList<>();

        for (int[] building : buildings) {
            events.add(new int[]{building[0], -building[2]});
            events.add(new int[]{building[1], building[2]});
        }

        events.sort((a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(a[0], b[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        PriorityQueue<Integer> maxHeap =
                new PriorityQueue<>(Collections.reverseOrder());

        maxHeap.offer(0);

        List<List<Integer>> result = new ArrayList<>();

        int previousMax = 0;

        for (int[] event : events) {

            int x = event[0];
            int height = event[1];

            if (height < 0) {
               
                maxHeap.offer(-height);
            } else {
                maxHeap.remove(height);
            }

            int currentMax = maxHeap.peek();

            if (currentMax != previousMax) {

                result.add(Arrays.asList(x, currentMax));

                previousMax = currentMax;
            }
        }

        return result;
    }
}