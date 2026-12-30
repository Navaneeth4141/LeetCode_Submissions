class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> uniqueCounter = new HashMap<>();
        for(String word : arr) {
            uniqueCounter.put(word, uniqueCounter.getOrDefault(word, 0) + 1);
        }
        int count = 0;
        for(String word : arr) {
            if(uniqueCounter.get(word) == 1) count++;
            if(count == k) return word;
        }
        return "";
    }
}