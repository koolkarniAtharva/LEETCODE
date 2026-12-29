class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> hm = new HashMap<>();
        for(String str :strs){
            char [] arr = str.toCharArray();
            Arrays.sort(arr);
            String Key = new String(arr);
            hm.computeIfAbsent(Key, key -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(hm.values());
        }
}