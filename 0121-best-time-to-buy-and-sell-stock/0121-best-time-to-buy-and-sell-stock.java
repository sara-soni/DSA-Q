class Solution 
{
    public int maxProfit(int[] prices) 
    {
        int[] v = new int[prices.length - 1];

        for(int i = 0; i < prices.length - 1; i++)
        {
            v[i] = prices[i+1] - prices[i];
        }

        int m = 0;
        int s = 0;
        int f = 0;

        for(int i = 0; i < v.length; i++)
        {
            if(v[i] > m)
                m = v[i];

            if(v[i] >= 0)
                f = 1;

            if(s + v[i] >= 0)
                s += v[i];
            else
                s = 0;

            if(f == 1)
                m = Math.max(m, s);
        }

        return m;
    }
}