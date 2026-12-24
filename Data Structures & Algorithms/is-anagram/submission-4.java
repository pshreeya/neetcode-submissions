class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        Map <Character, Integer> balance = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            balance.put(s.charAt(i), balance.getOrDefault(s.charAt(i), 0) + 1);
            balance.put(t.charAt(i), balance.getOrDefault(t.charAt(i), 0) - 1);
        }

        for (int count : balance.values()) {
            if (count != 0) return false;
        }
        return true;
    }
}
