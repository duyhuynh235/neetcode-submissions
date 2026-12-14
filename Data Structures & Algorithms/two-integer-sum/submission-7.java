public class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        // List<Integer> tmp = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[] {map.get(complement), i};
            }
            map.put(nums[i], i);

        }
        return new int[0];
    }
}
// 3 2 4 target 6
// 3

/*
3   6 -3 = 3         0
2 6 -2 = 4 put      1
4 6 -4 = 2 found    2

*/