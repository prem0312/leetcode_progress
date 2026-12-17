class Solution {
    public int maximumWealth(int[][] accounts) {
        int best = 0;
        for(int[] customer : accounts){
            int rowSum = 0;
            for(int money : customer){
                rowSum += money;
            }
            best = Math.max(best, rowSum);
        }
        return best;
    }
}