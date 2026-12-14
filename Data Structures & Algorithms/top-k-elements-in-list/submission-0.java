class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            int maxFreq = -1;
            int maxNum = 0;

            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() > maxFreq) {
                    maxFreq = entry.getValue();
                    maxNum = entry.getKey();
                }
            }
            res[i] = maxNum;
            map.remove(maxNum);
        }
        return res;
    }
}
