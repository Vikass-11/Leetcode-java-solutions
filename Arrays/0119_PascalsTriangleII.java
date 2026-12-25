import java.util.*;
class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer>row=new ArrayList<>();
        long val=1;
        row.add((int)val);
        for(int c=1;c<=rowIndex;c++){
            val=val*(rowIndex-c+1)/c;
            row.add((int)val);
        }
        return row;
    }
}