class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean canMap[][] = new boolean[128][128];
        for(int i = 0; i < mappings.length; i++){
            canMap[mappings[i][0]][mappings[i][1]] = true;
        }
        for(int i = 0; i <= s.length() - sub.length(); i++){
            boolean isMatch = true;
            for(int j = 0; j < sub.length(); j++){
                char sChar = s.charAt(i + j);
                char subChar = sub.charAt(j);
                if(sChar != subChar && !canMap[subChar][sChar]){
                    isMatch = false;
                    break;
                }
            }
            if(isMatch){
                return true;
            }
        }
        return false;
    }
}