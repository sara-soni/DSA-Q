class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        int n = s.length();

        for(int i=0;i<n;i++){
            if(sb.length()==0){
                sb.append(s.charAt(i));
                continue;
            }

            if((s.charAt(i)=='a' && sb.charAt(sb.length()-1)=='z') || (s.charAt(i)=='z' && sb.charAt(sb.length()-1)=='a')){
                sb.deleteCharAt(sb.length()-1);
                continue;
            }

            if(Math.abs(s.charAt(i) - sb.charAt(sb.length()-1))==1){
                sb.deleteCharAt(sb.length()-1);
                continue;
            }

            sb.append(s.charAt(i));
        }

        return sb.toString();
    }
}