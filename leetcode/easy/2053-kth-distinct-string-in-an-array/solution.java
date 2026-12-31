class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer> hm = new LinkedHashMap<>();
        int count=1;
        for(int i=0;i<arr.length;i++) {
            hm.put(arr[i],hm.getOrDefault(arr[i],0)+1);
        }
        for(Map.Entry<String,Integer> mapping : hm.entrySet()){
            if(mapping.getValue()==1)
            {
                if(count==k)
                    return mapping.getKey();
                count++;
            }
        }
        return "";
    }
}