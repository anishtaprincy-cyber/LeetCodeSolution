class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;

        int[] sorted = score.clone();
        Arrays.sort(sorted);

        Map<Integer, String> ranks = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int rank = n - i;

            if (rank == 1) {
                ranks.put(sorted[i], "Gold Medal");
            }
            else if (rank == 2) {
                ranks.put(sorted[i], "Silver Medal");
            }
            else if (rank == 3) {
                ranks.put(sorted[i], "Bronze Medal");
            }
            else {
                ranks.put(sorted[i], String.valueOf(rank));
            }
        }

        String[] result = new String[n];

        for (int i = 0; i < n; i++) {
            result[i] = ranks.get(score[i]);
        }

        return result;
    }
}