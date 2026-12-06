class Solution {
    public String foreignDictionary(String[] words) {
        int[] inDegree = new int[26];

        Map<Character, Set<Character>> mapOfNextChar = new HashMap<>();

        for (String word : words) {
            for (char ch : word.toCharArray()) {
                mapOfNextChar.putIfAbsent(ch, new HashSet<>());
            }
        }

        for (int idx = 0; idx < words.length - 1; idx++) {
            String word1 = words[idx];
            String word2 = words[idx + 1];
            int len = Math.min(word1.length(), word2.length());
            if (word1.length() > word2.length() && word1.startsWith(word2)) {
                return "";
            }
            for (int wordIdx = 0; wordIdx < len; wordIdx++) {
                char char1 = word1.charAt(wordIdx);
                char char2 = word2.charAt(wordIdx);
                if (char1 != char2) {
                    if (mapOfNextChar.get(char1).add(char2)) {
                        inDegree[char2 - 'a']++;
                    }
                    break;
                }
            }
        }

        Queue<Character> q = new LinkedList<>();
        for (char ch : mapOfNextChar.keySet()) {
            if (inDegree[ch - 'a'] == 0) {
                q.add(ch);
            }
        }

        StringBuilder str = new StringBuilder();

        while (!q.isEmpty()) {
            char currLetter = q.poll();
            str.append(currLetter);
            for (char nextChar : mapOfNextChar.getOrDefault(currLetter, new HashSet<>())) {
                inDegree[nextChar - 'a']--;
                if (inDegree[nextChar - 'a'] == 0) {
                    q.add(nextChar);
                }
            }
        }
        return str.length() == mapOfNextChar.size() ? str.toString() : "";
    }
}
