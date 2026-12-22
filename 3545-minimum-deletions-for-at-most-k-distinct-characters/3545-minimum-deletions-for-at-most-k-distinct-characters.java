class Solution {
    public int minDeletion(String s, int k) {
        int res=0;
        int[] freq=new int[26];
        for(char ch:s.toCharArray()){
            freq[ch-'a']++;
        }
        Arrays.sort(freq);
        for(int i=0;i<26-k;i++)
            res+=freq[i];
        return res;
    }
}