class Solution {
    public int maxScore(int[] arr, int k) {
        int n=arr.length;
        int max=0;
        int score=0;
        int i;
        int ep = 0;
        for(i=0;i<k;i++){
            score=score+arr[i];
            ep = i;
        }
        max=score;
        int j=arr.length-1;
        while(ep>=0){
            score = (score + arr[j]) - arr[ep];
            ep--;
            j--;
            // count++;
            max = Math.max(max,score);
        }
        return max;
    }
}