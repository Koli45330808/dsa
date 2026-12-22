class Solution {
    public int minDeletion(String s, int k) {

        char ch[]=s.toCharArray();
        
        HashSet<Character> sc = new HashSet<>();

        for(int i=0;i<ch.length;i++){
            sc.add(ch[i]);

        }
        int temp[]=new int[sc.size()];
        int m=0;

        for(char ch1:sc){

            
            int a=0;

            for(int j=0;j<ch.length;j++){

                if(ch1==ch[j]){
                    a++;

                }
            }
            temp[m++]=a;



           
        }


        int sum=0;

        Arrays.sort(temp);

        

        for(int i=0;i<temp.length-k;i++){

            sum=sum+temp[i];

                          

           
            
        }


       


        return sum;


        
    }
}