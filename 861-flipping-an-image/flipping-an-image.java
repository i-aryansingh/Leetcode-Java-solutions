class Solution {
    public int[][] flipAndInvertImage(int[][] image) {
        int m = image.length;
        int n = image.length;
        int [][] B = new int [m][n];
        for ( int i = 0; i<m; i++){
            for ( int j = 0 ; j<n; j++){
                B[i][j] = 1- image [i][n-1-j];
            }
        }
        return B;
    }
}