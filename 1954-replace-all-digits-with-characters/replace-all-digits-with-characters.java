class Solution {
    public String replaceDigits(String s) {



        StringBuilder sc=new StringBuilder();


        char ch[]=s.toCharArray();

        for(int i=0;i<ch.length;i++){

            if(i%2==0){
                sc.append(ch[i]);
                }
            else{

                int a=ch[i]-'0';

                char as=(char)(ch[i-1]+a);
                sc.append(as);


            }

                
           



       
        
    }
     return sc.toString();
    }
}