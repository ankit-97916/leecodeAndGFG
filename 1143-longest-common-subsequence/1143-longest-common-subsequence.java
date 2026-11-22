class Solution {
    public int longestCommonSubsequence(String s1, String s2) {
        int n  = s1.length();
        int m =  s2.length();

        int[][] dp  = new int[n+1][m+1];
        for(int i=0; i<=n; i++){
            for(int j= 0; j<=m; j++){
                dp[i][j] = -1;
            }
        }
        return lcs(s1, s2, s1.length()-1, s2.length()-1, dp);
    }

    public static int lcs(String s1, String s2, int i, int j,int[][] dp ){
        if(i < 0 || j < 0){
            return  0 ;
        }//

        if(dp[i][j] != -1)return dp[i][j];
        if(s1.charAt(i)  == s2.charAt(j)){
            return 1 + lcs(s1, s2, i-1, j-1, dp);
        }else{
           dp[i][j] =  Math.max(lcs(s1, s2 , i-1, j, dp),
          lcs(s1, s2, i, j-1, dp));
        }
        return dp[i][j];
        //
       

        
    }
}