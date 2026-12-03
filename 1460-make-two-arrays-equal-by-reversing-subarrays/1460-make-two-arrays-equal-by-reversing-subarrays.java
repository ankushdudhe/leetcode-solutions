class Solution {
    public boolean canBeEqual(int[] target, int[] arr) {
        Arrays.sort(target);
        Arrays.sort(arr);
        int i = 0;
        int j = 0;
        while(i < target.length && j < arr.length){
            if(target[i] != arr[j]){
                return false;
            }
            i++;
            j++;
        }
        return true;
    }
}