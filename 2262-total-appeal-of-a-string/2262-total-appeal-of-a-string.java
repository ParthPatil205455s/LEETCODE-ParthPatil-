class Solution {
    public long appealSum(String s) {
        
   
        long totalAppeal = 0;
        long currentAppeal = 0;
        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        for (int i = 0; i < s.length(); i++) {
            int charIdx = s.charAt(i) - 'a';
            
           
            currentAppeal += i - lastSeen[charIdx];
            
         
            totalAppeal += currentAppeal;
            
           
            lastSeen[charIdx] = i;
        }

        return totalAppeal;
    }
}