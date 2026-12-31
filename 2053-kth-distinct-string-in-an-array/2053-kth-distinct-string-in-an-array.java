class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq = new LinkedHashMap<>();
        
        // 1. Count occurrences of each string
        for (String word : arr) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        
        // 2. Find the k-th string with a frequency of 1
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() == 1) {
                k--;
                if (k == 0) {
                    return entry.getKey();
                }
            }
        }
        
        // 3. Return empty string if fewer than k distinct strings exist
        return "";
    }
}