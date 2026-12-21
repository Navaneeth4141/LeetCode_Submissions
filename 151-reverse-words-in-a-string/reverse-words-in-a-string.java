class Solution {
    public String reverseWords(String s) {
        String cleaned = s.strip();
        String[] words = cleaned.strip().split("\\s+");
        StringBuilder sb = new StringBuilder();
        for(int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if(i > 0) sb.append(" ");
        }
        return sb.toString();
    }
}