class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        boolean allInt[] = new boolean[101];
        for(int i = 0; i < bulbs.size(); i++){
            allInt[bulbs.get(i)] = !allInt[bulbs.get(i)];
        }
        for(int i = 0; i <= 100; i++){
            if(allInt[i]){
                ans.add(i);
            }
        }
        return ans;
    }
}