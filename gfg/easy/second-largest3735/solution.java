class Solution {
    public int getSecondLargest(int[] arr) {
        int highest = -1;
        int secondHighest = -1;
        
        for(int i=0;i<arr.length;i++)
        {
           if(highest<arr[i])
           {
              secondHighest = highest;
              highest=arr[i];
           }
           else if(secondHighest<arr[i] && arr[i]!=highest)
           {
               secondHighest=arr[i];
           }
        }
        return secondHighest;
        
    }
}