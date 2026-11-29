class Solution {
    public int twoCitySchedCost(int[][] costs) {
        int n = costs.length;
        int[] arr = new int[n];
        int idx = 0;
        for(int i = 0;i < costs.length;i++){
            arr[idx++] = costs[i][0] - costs[i][1];
        }
        Arrays.sort(arr);
        n = arr.length / 2;
        boolean[] visited = new boolean[2 * n];
        int sum = 0;
        for(int i = 0;i < n;i++){
            for(int j = 0;j < 2 * n;j++){
                if(!visited[j] && costs[j][0] - costs[j][1] == arr[i]){
                    sum += costs[j][0];
                    visited[j] = true;
                    break;
                }
            }
        }
        for(int i = 0;i < 2 * n;i++){
            if(visited[i] == false){
                sum += costs[i][1];
            }
        }
        return sum;
    }
}