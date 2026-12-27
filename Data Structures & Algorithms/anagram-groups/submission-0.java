class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> map = new HashMap<>();

        List<List<String>> output  = new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {

            int[] alphabets = new int[26];

            for (int j = 0; j < strs[i].length(); j++) {
                alphabets[strs[i].charAt(j) - 'a']++;
            }

            String alphabetString = Arrays.toString(alphabets);
            if (map.containsKey(alphabetString)) {
                map.get(alphabetString).add(strs[i]);
            } else {
                map.put(alphabetString, new ArrayList<>(List.of(strs[i])));
            }
        }

        for (var value : map.values()) {
            output.add(value);
        }
        return output;
    }
}
