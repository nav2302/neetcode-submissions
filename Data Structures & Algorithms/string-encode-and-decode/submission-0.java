class Solution {

    public String encode(List<String> strs) {
        StringBuilder result = new StringBuilder();
        for (String str : strs) {
            result.append(str.length()).append("#").append(str);
        }
        return result.toString();
    }

    // "4#Hello5#World"
    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int j = i;
            while(str.charAt(j) != '#'){
                j++;
            }
            int length_of_string = Integer.parseInt(str.substring(i, j));
            String actualWord = str.substring(j+1, j+1+length_of_string);
            result.add(actualWord);
            i = j+1+length_of_string;
        }
        return result;
    }
}
