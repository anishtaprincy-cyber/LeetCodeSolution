class Solution {
    public boolean containsNearbyAlmostDuplicate(
            int[] nums, int indexDiff, int valueDiff) {

        if (indexDiff <= 0 || valueDiff < 0) {
            return false;
        }

        Map<Long, Long> buckets = new HashMap<>();

        long bucketSize = (long) valueDiff + 1;

        for (int i = 0; i < nums.length; i++) {

            long num = nums[i];

            long bucketId = Math.floorDiv(num, bucketSize);

            if (buckets.containsKey(bucketId)) {
                return true;
            }

            if (buckets.containsKey(bucketId - 1) &&
                num - buckets.get(bucketId - 1) <= valueDiff) {
                return true;
            }

            if (buckets.containsKey(bucketId + 1) &&
                buckets.get(bucketId + 1) - num <= valueDiff) {
                return true;
            }

            buckets.put(bucketId, num);

            if (i >= indexDiff) {
                long oldNum = nums[i - indexDiff];
                long oldBucketId = Math.floorDiv(oldNum, bucketSize);
                buckets.remove(oldBucketId);
            }
        }

        return false;
    }
}