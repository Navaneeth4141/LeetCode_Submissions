class Solution {
    public String decodeMessage(String key, String message) {
        char[] mapping = new char[26];
        char next = 'a';

        for(int i = 0; i < key.length(); i++) {
            char c = key.charAt(i);
            if(c != ' ' && mapping[c - 'a'] == 0) {
                mapping[c - 'a'] = next;
                next++;
            }
        }

        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            if(c == ' ') sb.append(' ');
            else sb.append(mapping[c - 'a']);
        }
        return sb.toString();
    }
}