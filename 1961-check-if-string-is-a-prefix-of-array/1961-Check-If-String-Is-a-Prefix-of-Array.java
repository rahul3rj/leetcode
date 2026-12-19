class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int count = 0;
        int idx = 0;
        while(count < s.length()){
            if(idx == words.length){
                return false;
            }
            String curr = words[idx];
            int i = 0;
            while(i < curr.length()){
                if(count == s.length() || curr.charAt(i) != s.charAt(count)){
                    return false;
                }
                i++;
                count++;
            }
            idx++;
        }
        return true;
    }
}