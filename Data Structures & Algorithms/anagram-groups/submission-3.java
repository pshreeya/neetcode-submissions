class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groupStrings = new HashMap<>();

        for (String m : strs) {
            int[] count = new int[26];

            for (int i = 0; i < m.length(); i++) {
                char c = m.charAt(i);

                count[c - 'a'] += 1;

            }
            String key = Arrays.toString(count); //convert count to a string key
            groupStrings.putIfAbsent(key, new ArrayList<>()); //create list if it doesn't exist
            groupStrings.get(key).add(m); //add m to it
        }
        List<List<String>> valuesList = new ArrayList<>(groupStrings.values());
        return valuesList;
    }
}
