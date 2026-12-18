class Solution {
    public void rotate(int[][] matrix) {
        reverse(matrix);
    }
    void reverse(int[][] matrix){
        transpose(matrix);
        for(int[] row:matrix){
            int left = 0;
            int right = matrix.length-1;

            while(left<right){
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
                left++;
                right--;
            }
        }
    }
    void transpose(int[][] matrix){
        for(int i=0; i<matrix.length; i++){
            for(int j=i+1; j<matrix.length; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
    }
}