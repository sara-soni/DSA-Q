class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {
                // 1. Greedily try placing a bucket to the right (i + 1)
                if (i + 1 < n && hamsters.charAt(i + 1) == '.') {
                    buckets++;
                    // Jump 2 steps ahead (loop's i++ makes it 3 total)
                    // This skips the bucket at i + 1 and any hamster already fed at i + 2
                    i += 2; 
                } 
                // 2. Otherwise, check if we can place a bucket to the left (i - 1)
                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    buckets++;
                } 
                // 3. Neither side has an empty spot; impossible to feed this hamster
                else {
                    return -1;
                }
            }
        }

        return buckets;
    }
}