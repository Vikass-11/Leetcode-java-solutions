import java.util.*;
class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>triangle=new ArrayList<>();
        for(int r=0;r<numRows;r++){
            List<Integer>row=new ArrayList<>();
            long val=1;
            row.add((int)val);

            for(int c=1;c<=r;c++){
                val=val*(r-c+1)/c;
                row.add((int)val);
            }
            triangle.add(row);
        }
        return triangle;
    }
}