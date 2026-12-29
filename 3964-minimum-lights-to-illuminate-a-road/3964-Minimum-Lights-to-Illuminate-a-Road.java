class Solution {
    public int minLights(int[] lights) {
        int arr[] = new int[lights.length + 1];
        for(int i = 0; i < lights.length; i++){
            if(lights[i] != 0){
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(lights.length - 1, i + lights[i]);
                arr[left]++;
                arr[right + 1]--;
            }
        }
        int active = 0;
        int range = 0;
        int count = 0;
        for(int i = 0; i < lights.length; i++){
            active += arr[i];
            if(active == 0){
                range++;
            }else{
                count += (range + 2) / 3;
                range = 0;
            }
        }
        if (range > 0) {
            count += (range + 2) / 3;
        }
        return count;
    }
}