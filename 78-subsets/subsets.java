class Solution {
    private void solver(int[] nums, int i , List<Integer> li, List<List<Integer>> ans){
        if(i==nums.length)
        {
            ans.add(new ArrayList<>(li));
            return;
        }
        li.add(nums[i]);
        solver(nums,i+1,li,ans);
        li.remove(li.size()-1);
        solver(nums,i+1,li,ans);

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> li = new ArrayList<>();
        solver(nums,0,li,ans);
        return ans;
    }
}