class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxi = -1;
        int ele = -1;

        for(Integer key : map.keySet()) {
            if(map.get(key) > maxi) {
                maxi = map.get(key);
                ele = key;
            }
        }

        return maxi > (nums.length / 2) ? ele : -1;

    }
}