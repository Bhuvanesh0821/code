class Solution {
    public void rotate(int[] nums, int k) {
         int n = nums.length;
        int[] b = nums.clone();
        for (int i = 0; i < n; i++)
            nums[(i + k) % n] = b[i];
    }
}