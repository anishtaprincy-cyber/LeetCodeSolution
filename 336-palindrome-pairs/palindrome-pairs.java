class Solution {

    public List<List<Integer>> palindromePairs(String[] words) {
        List<List<Integer>> result = new ArrayList<>();

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            map.put(words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            int len = word.length();

            for (int j = 0; j <= len; j++) {

                String left = word.substring(0, j);
                String right = word.substring(j);

                if (isPalindrome(left)) {
                    String reverse = new StringBuilder(right)
                            .reverse().toString();

                    if (map.containsKey(reverse) &&
                        map.get(reverse) != i) {

                        result.add(Arrays.asList(map.get(reverse), i));
                    }
                }

                if (j != len && isPalindrome(right)) {
                    String reverse = new StringBuilder(left)
                            .reverse().toString();

                    if (map.containsKey(reverse) &&
                        map.get(reverse) != i) {

                        result.add(Arrays.asList(i, map.get(reverse)));
                    }
                }
            }
        }

        return result;
    }

    private boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}