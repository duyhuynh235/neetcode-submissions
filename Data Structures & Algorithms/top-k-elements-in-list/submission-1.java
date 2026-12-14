class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<Integer> prio = new PriorityQueue<>((a,b) -> map.get(a) - map.get(b));
        for(int key : map.keySet()){
            prio.add(key);
            if(prio.size() > k) prio.poll();
        }
        int[] res = new int[k];
        for(int i = 0;i<k;i++){
            res[i] = prio.poll();       }
        return res;
    }
}
