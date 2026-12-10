class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder sb = new StringBuilder();
        int length1 = word1.length();
        int length2 = word2.length();
        int loopCount = Math.min(length1, length2);
        for(int i = 0; i < loopCount; i++) {
            sb.append(word1.charAt(i));
            sb.append(word2.charAt(i));
        }
        if(length1 > length2) {
            sb.append(word1.substring(loopCount, word1.length()));
        } else if (length2 > length1){
            sb.append(word2.substring(loopCount, word2.length()));
        }
        return sb.toString();
    }
}