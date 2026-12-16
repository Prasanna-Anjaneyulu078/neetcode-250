class Solution {
    public int removeElement(int[] nums, int val) {
        int i = 0, j = 0, n = nums.length;

        while(j < n) {
            if(nums[j] != val) {
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                i++;
                j++;
            } else {
                j++;
            }
        }

        return i;
    }
}