class Solution {
    public void sets(int index, int[] arr, List<List<Integer>> ans, List<Integer> ds){
        if(index==arr.length){
            ans.add(new ArrayList<>(ds));
            return ;
        }
        ds.add(arr[index]);
        sets(index+1, arr, ans, ds);

        ds.remove(ds.size()-1);

        sets(index+1, arr, ans ,ds);
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans =  new ArrayList<>();
        List<Integer> ds = new ArrayList<>();

        sets(0, nums, ans ,ds);

        return ans;

        
    }
}