class Solution {
    public boolean searchInRow(int matrix[][], int key, int row){
        int n = matrix[0].length;
        int st = 0, end = n-1;
        while(st <= end){
            int mid = (st+end)/2;
            if(key == matrix[row][mid]){
                return true;
            } else if(key > matrix[row][mid]){
                st = mid+1;
            } else{
                end = mid-1;
            }
        }
        return false;
    }
    public boolean searchMatrix(int matrix[][], int key){
        int m = matrix.length, n = matrix[0].length;
        int startRow = 0, endRow = m-1;
        while(startRow <= endRow){
            int midRow = (startRow+endRow)/2;
            if(key >= matrix[midRow][0] && key <= matrix[midRow][n-1]){
                return searchInRow(matrix, key, midRow);
            } else if(key > matrix[midRow][n-1]){
                startRow = midRow+1;
            } else{
                endRow = midRow-1;
            }
        } 
        return  false;
    }
}