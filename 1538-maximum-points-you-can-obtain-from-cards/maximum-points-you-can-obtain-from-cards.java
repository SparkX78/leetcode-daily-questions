class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int total = 0;
        for(int p : cardPoints){
            total += p;
        }
        int windowSum = 0;
        for(int i = 0; i < n-k; i++){
            windowSum += cardPoints[i];
        }
        int minWindow = windowSum;
        for(int i = n-k; i < n; i++){
            windowSum += cardPoints[i] - cardPoints[i- (n-k)];
            minWindow = Math.min(minWindow, windowSum);
        }
        return total - minWindow;
    }
}