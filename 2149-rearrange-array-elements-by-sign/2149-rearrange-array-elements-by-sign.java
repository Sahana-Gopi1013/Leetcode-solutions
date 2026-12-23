class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n=nums.length;
        int[] result=new int[n];
        int p=0;
        int neg=1;
        for(int i=0;i<nums.length;i++){
            if (nums[i]>0){
                result[p]=nums[i];
                p+=2;
            }
            else{
                result[neg]=nums[i];
                neg+=2;
            }
        }
        return result;
    }
}