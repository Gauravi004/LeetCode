class Solution {
    public boolean isSafe(int row, int col, char[][]ds, int n){
        int duprow =  row;
        int dupcol = col;

        while(row>=0 && col>=0){
            if(ds[row][col]=='Q'){
                return false;
            }
            row--;
            col--;
        }

        row = duprow;
        col = dupcol;
        while(col>=0){
            if(ds[row][col] == 'Q'){
                return false;
            }
            col--;
        }

        col = dupcol; 
        row= duprow;
        while(row<n && col>=0){
            if(ds[row][col]=='Q'){
                return false;
            }
            row++;
            col--;

        }
return true;

    }
    public void solve(int col, List<List<String>> ans, char[][]ds, int n){
        if(col==n){
            List<String> temp = new ArrayList<>();

            for(int i=0; i<n; i++){
                temp.add(new String(ds[i]));
            }

            ans.add(temp);
            return;    
        }

        for(int row = 0; row<n; row++){
            if(isSafe(row, col, ds, n)){
                ds[row][col] = 'Q';
                solve(col+1, ans, ds, n);
                ds[row][col]='.';
            }
        }
         
    }
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] ds = new char[n][n];

        for(int i=0; i<n; i++){
            Arrays.fill(ds[i], '.');
        }
        solve(0, ans, ds, n);

        return ans;
    }
}