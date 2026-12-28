class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map <Integer, Integer> numsMap = new HashMap<>();
        //we're building the map
        for (int i = 0; i < nums.length ; i++) {
            numsMap.put(nums[i], i);
        }

        for (int j = 0; j < nums.length; j++) {
            int diff = target - nums[j];
            if (numsMap.containsKey(diff) && numsMap.get(diff) != j) {
                return new int[]{j, numsMap.get(diff)};
            } //else it automatically goes to j ++, and checks for the new diff
        }
        return new int[]{};
    }
}
