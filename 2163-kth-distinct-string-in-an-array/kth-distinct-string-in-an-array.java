class Solution {
    public String kthDistinct(String[] arr, int k) {

        StringBuilder sc=new StringBuilder();
        int b=0;

        String ask="";

        for(int i=0;i<arr.length;i++){
            int a=0;
            for(int j=0;j<arr.length;j++){
                if(arr[i].equals(arr[j])){
                    a++;
                }
            }
            if(a==1){
                b++;
                ask=arr[i];

            }

            if(b==k){

            return ask;
                
            }
        }

        return "";
    }
}