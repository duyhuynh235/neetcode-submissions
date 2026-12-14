class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        for(int i = 0;i<strs.length;i++){
            char[] s = strs[i].toCharArray();
            Arrays.sort(s);
            String parts = new String(s);
            if(!map.containsKey(parts)){
                map.put(parts, new ArrayList<>());
            }
            map.get(parts).add(strs[i]);
            
        }
        return new ArrayList<>(map.values());
    }
}
