class Solution {
    public int maxScore(String s) {
        int max = 0;

        for(int i = 1; i < s.length(); i++){
            int l1 = 0;
            int l2 = 0;
            String s1 = s.substring(0, i);
            String s2 = s.substring(i , s.length());

            for(char c : s1.toCharArray()){
                if(c == '0') l1++;
            }

            for(char c : s2.toCharArray()){
                if(c == '1') l2++;
            }

            max = Math.max(max, l1 + l2);


        }
        return max;        
    }
}