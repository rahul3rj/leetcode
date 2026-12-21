class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = operations.length - 1; i >= 0; i--){
            map.put(operations[i][0], map.getOrDefault(operations[i][1], operations[i][1]));
        }
        for(int i = 0; i < nums.length; i++){
            if(map.containsKey(nums[i])){
                nums[i] = map.get(nums[i]);
            }
        }
        return nums;
    }
}