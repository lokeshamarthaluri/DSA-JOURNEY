// Problem: Count Rotations With Exactly K Equal Adjacent Pairs
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/count-rotations-with-exactly-k-equal-adjacent-pairs/
// Solved on: 2026-12-13T13:28:52.448Z

class Solution {
    public int countRotations(String s, int k) {
        int n=s.length();
        int ans=0;
        for(int start=0;start<n;start++){
            int score=0;
            for(int i=0;i<n-1;i++){
                char first=s.charAt((start+i)%n);
                char second=s.charAt((start+i+1)%n);
                if(first==second){
                    score++;
                }
            }
            if(score==k){
                ans++;
            }
        }
        return ans;
    }
}