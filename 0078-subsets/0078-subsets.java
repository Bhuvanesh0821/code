class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> r = new ArrayList<>();
        r.add(new ArrayList<>());
        for (int x : nums) {
            int n = r.size();
            for (int i = 0; i < n; i++) {
                List<Integer> s = new ArrayList<>(r.get(i));
                s.add(x);
                r.add(s);
            }
        }
        return r;
    }
}