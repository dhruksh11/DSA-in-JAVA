class Solution {
    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap();
        int len = nums.length;
        for (int i = 0; i < len; i++) {
            map.put(nums[i], i);
        }
        int result[] = new int[2];
        for (int i = 0; i < len; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement) && map.get(complement) !=i) {
                result[0] = i;
                result[1] = map.get(complement);
                break;
            }
        }
        return result;
    }
}
