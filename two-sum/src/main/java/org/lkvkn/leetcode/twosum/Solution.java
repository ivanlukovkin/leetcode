package org.lkvkn.leetcode.twosum;

import java.util.HashMap;
import java.util.Map;

public class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> valuesToIndexMap = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];
            int rest = target - current;
            if (valuesToIndexMap.containsKey(rest)) {
                return new int[] {valuesToIndexMap.get(rest), i};
            }
            valuesToIndexMap.put(current, i);
        }
        return new int[0];
    }
}
