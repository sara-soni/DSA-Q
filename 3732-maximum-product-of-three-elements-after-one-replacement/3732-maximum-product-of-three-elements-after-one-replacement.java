class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;
        for(int num : nums){
            long abs = Math.abs((long) num);
            if(abs > max1){
                max2 = max1;
                max1= abs;
            }
            else if(abs > max2){
                max2 = abs;
            }
        }
        return max1 * max2 * 100000;
        
    }
}