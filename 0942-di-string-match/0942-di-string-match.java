class Solution {
    public int[] diStringMatch(String s) {
        int l = 0, h = s.length();
        int[] res  = new int[s.length() + 1];

        for(int i=0; i<s.length(); i++) {
            if(s.charAt(i) == 'I') {
                res[i] = l;
                l++;
            } else {
                res[i] = h;
                h--;
            }
        }

        res[s.length()] = h;
        
        return res;
    }
}