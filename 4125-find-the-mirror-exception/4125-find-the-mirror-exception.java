class Solution {
    public int findMirrorException(int[] nums) {
        int n = nums.length;
        for(int i = 0;i < n;i++){
        int result = 0;
        int val = nums[i];
            while(val > 0){
                int digit = val % 10;
                result = result * 10 + digit;
                val /= 10; 
            }
            boolean flag = false;
            for(int j = 0;j < n;j++){
                if(result == nums[j]){
                    flag = true;
                    break;
                }
            }
            if(!flag){
                return nums[i];
            }
        }
        return -1;
    }
}