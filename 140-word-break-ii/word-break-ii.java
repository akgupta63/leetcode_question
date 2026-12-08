
import java.util.*;

class Solution {
    Map<Integer, List<String>> memo = new HashMap<>();
    Set<String> set = new HashSet<>();

    public List<String> wordBreak(String s, List<String> wordDict) {
        set.addAll(wordDict);
        return dfs(s, 0);
    }

    private List<String> dfs(String s, int start) {
        if (memo.containsKey(start)) {
            return memo.get(start);
        }

        List<String> result = new ArrayList<>();

        if (start == s.length()) {
            result.add("");
            return result;
        }

        for (int end = start + 1; end <= s.length(); end++) {
            String word = s.substring(start, end);

            if (set.contains(word)) {
                List<String> next = dfs(s, end);

                for (String suffix : next) {
                    if (suffix.isEmpty()) {
                        result.add(word);
                    } else {
                        result.add(word + " " + suffix);
                    }
                }
            }
        }

        memo.put(start, result);
        return result;
    }
}
