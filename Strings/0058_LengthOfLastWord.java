class Solution {
    public int lengthOfLastWord(String s) {
        boolean val=false;
        int count=0;
        for(int i=s.length()-1;i>=0;i--){
            char ch=s.charAt(i);
            if(val&&ch==' '){
                break;
            }else if(ch!=' '){
                val=true;
                count++;
            }
        }
        return count;
    }
}