class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int n = tokens.length;
        Arrays.sort(tokens);
        int l = 0;
        int r = n - 1;
        int score = 0;
        int ans = 0;

        while(l <= r)
        {
            if(tokens[l] <= power)
            {
                score++;
                ans = Math.max(ans, score);
                power -= tokens[l];
                l++;
            }
            else if(score > 0)
            {
                score--;
                power += tokens[r];
                r--;
            }
            else break;
        }
        return ans;
    }
}