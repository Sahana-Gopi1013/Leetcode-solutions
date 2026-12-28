class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer>result=new ArrayList<>();
        for(int i=0;i<=rowIndex;i++){
            List<Integer>row=new ArrayList<>();
            for(int j=0;j<=i;j++){
                if (j==0||j==i){
                    row.add(1);
                }
                else{
                    int sum=result.get(j-1)+result.get(j);
                    row.add(sum);
                }

            }
            result=row;
        }
        return result;
        
    }
}