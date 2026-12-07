class Solution {
    public int minimumBuckets(String hamsters) {
        int n = hamsters.length();
        int ans = 0;
        int[] mark = new int[n];

        for (int i = 0; i < n; i++) {
            if (hamsters.charAt(i) == 'H') {

                if (i - 1 >= 0 && mark[i - 1] == 1) {
                    continue;
                }

                if (i + 1 < n && hamsters.charAt(i + 1) != 'H') {
                    mark[i + 1] = 1;
                    ans++;
                }

                else if (i - 1 >= 0 && hamsters.charAt(i - 1) == '.') {
                    mark[i - 1] = 1;
                    ans++;
                }

                else {
                    return -1;
                }
            }
        }

        return ans;
    }
}