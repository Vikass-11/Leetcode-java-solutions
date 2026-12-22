import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr=new int[101];
        Arrays.fill(arr,0);
        for(int num:bulbs){
            arr[num]^=1;
        }
        List<Integer> result=new ArrayList<>();

        for(int i=1;i<=100;i++){
            if(arr[i]==1){
                result.add(i);
            }
        }
        return result;
    }
}