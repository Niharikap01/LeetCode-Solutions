
class Solution {
    public int[] platesBetweenCandles(String s, int[][] queries) {

        int n = s.length();

        int[] prefix = new int[n];
        int[] left = new int[n];
        int[] right = new int[n];

        // STEP 1: Build prefix array
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == '*') {
                count++;
            }

            prefix[i] = count;
        }

        // STEP 2: Build left array
        int lastBar = -1;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == '|') {
                lastBar = i;
            }

            left[i] = lastBar;
        }

        // STEP 3: Build right array
        int nextBar = -1;

        for (int i = n - 1; i >= 0; i--) {

            if (s.charAt(i) == '|') {
                nextBar = i;
            }

            right[i] = nextBar;
        }

        // STEP 4: Answer queries
        int[] answer = new int[queries.length];

        for (int q = 0; q < queries.length; q++) {

            int start = queries[q][0];
            int end = queries[q][1];

            int l = right[start];
            int r = left[end];

            if (l != -1 && r != -1 && l < r) {
                answer[q] = prefix[r] - prefix[l];
            } 
            else {
                answer[q] = 0;
            }
        }

        return answer;
    }
}
