class Solution {
    public int romanToInt(String s) {
        int[] arr=new int[26];
        arr['I'-'A']=1;
        arr['V'-'A']=5;
        arr['X'-'A']=10;
        arr['L'-'A']=50;
        arr['C'-'A']=100;
        arr['D'-'A']=500;
        arr['M'-'A']=1000;
        int sum=0;
        int prev=0;
        for(int i=s.length()-1;i>=0;i--){
            int x=arr[s.charAt(i)-'A'];
            if(x<prev){
                sum-=x;
            }else{
                sum+=x;
            }
            prev=x;
        }
        return sum;
    }
}