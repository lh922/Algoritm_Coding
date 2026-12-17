import java.util.*;

class Solution
{
    static int nextRound(int n) {
        return (n + 1) / 2;
    }
    
    public int solution(int n, int a, int b)
    {
        int answer = 0;

        while(true) {
            if(a == b) break;
            
            a = nextRound(a);
            b = nextRound(b);
            answer++;
        }

        return answer;
    }
}