class Solution {
    public int firstMatchingIndex(String s) {
        char ch[]=s.toCharArray();
        

    for(int i=0;i<ch.length-1/2;i++){
        if(ch[i]==ch[ch.length-1-i]){

            return i;
        }
    }
        

        return -1;
    }
}