class Solution {
    public int majorityElement(int[] nums) {
        int cnt1 = 0, cnt2 = 0;
        int ele1 = 0, ele2 = 0;

        for (int num : nums) {
            if (cnt1 > 0 && ele1 == num) {
                cnt1++;
            } else if (cnt2 > 0 && ele2 == num) {
                cnt2++;
            } else if (cnt1 == 0) {
                ele1 = num;
                cnt1 = 1;
            } else if (cnt2 == 0) {
                ele2 = num;
                cnt2 = 1;
            } else {
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = 0;
        cnt2 = 0;

        for (int num : nums) {
            if (num == ele1) cnt1++;
            else if (num == ele2) cnt2++;
        }

        if (cnt1 > nums.length / 2) return ele1;
        if (cnt2 > nums.length / 2) return ele2;

        return -1;
    }
}