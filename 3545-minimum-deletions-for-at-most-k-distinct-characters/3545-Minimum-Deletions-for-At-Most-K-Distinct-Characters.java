class Solution {
    public int minDeletion(String s, int k) {
        int freq[] = new int[26];
        for(int i = 0 ; i < s.length(); i++){
            freq[s.charAt(i) - 'a']++; 
        }
        Arrays.sort(freq);
        int ans = 0;
        int distinct = 0;
        for(int i = 0; i < 26; i++){
            if(freq[i] > 0) distinct++;
        }
        for(int i = 0; i < 26 && distinct > k; i++){
            if(freq[i] > 0){
                ans += freq[i];
                distinct--;
            }
        }
        return ans;
    }
}