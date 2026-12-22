class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

    List<String> words = Arrays.asList(strs);
    Map<String, List<String>> map= new HashMap<>();
    for (int i=0; i<words.size(); i++) {
        char[] ch = words.get(i).toCharArray();
        Arrays.sort(ch);
        String st = new String(ch);
        if (map.containsKey(st)) {
            map.get(st).add(words.get(i));
        } else {
            List<String> list = new ArrayList<>();
            list.add(words.get(i));
            map.put(st, list);
        }
    }
      List<List<String>> result = new ArrayList<>(map.values());
        return result;
    }
    
}
