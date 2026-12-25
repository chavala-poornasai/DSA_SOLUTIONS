class Solution {
    public ArrayList<ArrayList<String>> anagrams(String[] arr) {
        
        int n = arr.length;  
        HashMap<String,ArrayList<String>> hmList = new HashMap<>();
        for(int i=0;i<arr.length;i++) {
            char[] chararray = arr[i].toCharArray();
            Arrays.sort(chararray);
            String sortedWord = new String(chararray);
            if(hmList.containsKey(sortedWord)){
                hmList.get(sortedWord).add(arr[i]);
            }
            else {
                hmList.put(sortedWord,new ArrayList<String>(List.of(arr[i])));
            }
        }
        ArrayList<ArrayList<String>> darList = new ArrayList<>(hmList.values());
        return darList;
    }
}