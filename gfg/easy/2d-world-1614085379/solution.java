class Solution {
    public void twoDimensional(ArrayList<ArrayList<Integer>> mat) {
       for(ArrayList<Integer> al : mat) {
           for(int num :al) {
               System.out.print(num + " ");
           }
           System.out.println();
       }
    }
}