class SummaryRanges {

    private TreeMap<Integer, Integer> map;

    public SummaryRanges() {
        map = new TreeMap<>();
    }

    public void addNum(int value) {

        Map.Entry<Integer, Integer> lower =
            map.floorEntry(value);

        Map.Entry<Integer, Integer> higher =
            map.ceilingEntry(value);

        
        if (lower != null && lower.getValue() >= value) {
            return;
        }

        boolean connectLeft =
            lower != null && (long) lower.getValue() + 1 == value;

        boolean connectRight =
            higher != null && (long) value + 1 == higher.getKey();

        if (connectLeft && connectRight) {

            int start = lower.getKey();
            int end = higher.getValue();

            map.put(start, end);
            map.remove(higher.getKey());

        } else if (connectLeft) {

            map.put(lower.getKey(), value);

        } else if (connectRight) {

            int end = higher.getValue();

            map.remove(higher.getKey());
            map.put(value, end);

        } else {

            map.put(value, value);
        }
    }

    public int[][] getIntervals() {

        int[][] result = new int[map.size()][2];

        int index = 0;

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            result[index][0] = entry.getKey();
            result[index][1] = entry.getValue();
            index++;
        }

        return result;
    }
}