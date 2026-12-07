import java.util.*;

class Solution {
    public String frequencySort(String s) {
        // 1. Count frequency of each character
        Map<Character, Integer> freqMap = new HashMap<>();
        int maxFreq = 0;
        for (char c : s.toCharArray()) {
            int count = freqMap.getOrDefault(c, 0) + 1;
            freqMap.put(c, count);
            maxFreq = Math.max(maxFreq, count);
        }

        // 2. Create buckets where index = frequency
        @SuppressWarnings("unchecked")
        List<Character>[] buckets = new List[maxFreq + 1];
        for (int i = 0; i <= maxFreq; i++) {
            buckets[i] = new ArrayList<>();
        }

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            buckets[entry.getValue()].add(entry.getKey());
        }

        // 3. Build result from highest frequency down to 1
        StringBuilder sb = new StringBuilder(s.length());
        for (int freq = maxFreq; freq >= 1; freq--) {
            for (char c : buckets[freq]) {
                for (int k = 0; k < freq; k++) {
                    sb.append(c);
                }
            }
        }

        return sb.toString();
    }
}