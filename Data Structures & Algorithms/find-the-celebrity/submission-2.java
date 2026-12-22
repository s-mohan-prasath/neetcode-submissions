/* The knows API is defined in the parent class Relation.
      boolean knows(int a, int b); */

public class Solution extends Relation {
    public int findCelebrity(int n) {
        boolean[] notCelebrity = new boolean[n];
        for(int c = 0;c<n;c++){
            for(int f = 0;f<n;f++){
                if(c==f)continue;
                if(knows(f,c)){
                    notCelebrity[f] = true;
                }else{
                    notCelebrity[c] = true;
                }
            }
        }
        for(int i = 0;i<n;i++){
            if(!notCelebrity[i])return i;
        }
        return -1;
    }
}
