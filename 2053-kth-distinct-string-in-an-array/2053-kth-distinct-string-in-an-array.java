class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map = new HashMap<>();
        for(String ele : arr){
            if(!map.containsKey(ele)){
                map.put(ele,1);
            }
            else{
                map.put(ele,map.get(ele) + 1);
            }
        }
        String str = "";
        for(String ele : arr){
            if(map.get(ele) == 1){
                k--;
            }
            if(k == 0){
                return ele;
            }
        }
        return str;
    }
}