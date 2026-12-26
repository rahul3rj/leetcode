class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();
        List<Integer> allInt = new ArrayList<>();
        for(int i = 0; i < 100; i++){
            allInt.add(0);
        }
        for(int i = 0; i < bulbs.size(); i++){
            if(allInt.get(bulbs.get(i) - 1) == 0){
                allInt.set(bulbs.get(i) - 1, 1);
            }else{
                allInt.set(bulbs.get(i) - 1, 0);
            }
        }
        for(int i = 0; i < allInt.size(); i++){
            if(allInt.get(i) == 1){
                ans.add(i + 1);
            }
        }
        return ans;
    }
}