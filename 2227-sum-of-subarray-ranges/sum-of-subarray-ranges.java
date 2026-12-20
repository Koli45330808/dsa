class Solution {
    public long subArrayRanges(int[] nums) {


        long sum=0;


        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
               int a = Integer.MAX_VALUE;
                int b = Integer.MIN_VALUE;
                for(int k=i;k<=j;k++){

                 a = Math.min(a,nums[k]);
                 b = Math.max(b,nums[k]);
                }
                


                sum=sum+Math.abs(b-a);
            }
        }


        return sum;
        
    }
}