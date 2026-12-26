class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> lst = new ArrayList<>();
        back(nums, 0, lst, ans);
        return ans;
    }

    public void back(int[] nums, int i, List<Integer> lst, List<List<Integer>> ans) {
        if (i == nums.length) {
            ans.add(new ArrayList<>(lst));
            return;
        }
        
            lst.add(nums[i]);
            back(nums, i + 1, lst, ans);

            lst.removeLast();

            int j = i+1;
            while(j < nums.length && nums[j] == nums[i]) j++;
            back(nums, j, lst, ans);
        
    }
}