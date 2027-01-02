class Solution {
    public int secondHighest(String s) {

        HashSet<Integer> sc=new HashSet<>();

        char ch[]=s.toCharArray();


        for(int i=0;i<ch.length;i++){


             if (Character.isDigit(ch[i])) {

                int a = ch[i] - '0';

                sc.add(a);
            }



        }

        int temp[]=new int[sc.size()];

          int i=0;
        for(int ask:sc){

            temp[i]=ask;
            i++;

        }

        Arrays.sort(temp);


        if(temp.length<2){
            return -1;
        }


       return temp[temp.length-2];
        
    }
}