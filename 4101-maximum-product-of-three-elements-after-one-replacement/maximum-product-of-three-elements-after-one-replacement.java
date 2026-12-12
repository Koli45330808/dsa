class Solution {
    public long maxProduct(int[] nums) {

        long m=100000;

      Arrays.sort(nums);
      long sum=1;

      int temp[]=new int[nums.length];

      for(int j=0;j<nums.length;j++){

        temp[j]=Math.abs(nums[j]);

      }

      Arrays.sort(temp);
      int c=0;

      for(int  j=temp.length-1;j>=0;j--){

        if(c<2){
        sum=sum*temp[j];
        }
        else{
            break;
        }
        c++;


      }


      long ask=sum*m;

      return ask;


        
    }
}