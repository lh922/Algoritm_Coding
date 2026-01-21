import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
      
      int N = Integer.parseInt(br.readLine());
      List<int[]> persons = new ArrayList<>();
      
      for (int i = 0; i < N; i++) {
        String[] input = br.readLine().split(" ");
        int weight = Integer.parseInt(input[0]);
        int height = Integer.parseInt(input[1]);
        persons.add(new int[]{weight, height});
      }
      
      StringBuilder sb = new StringBuilder();
      for (int i = 0; i < N; i++) {
        int rank = 1;
        int[] current = persons.get(i);
        
        for (int j = 0; j < N; j++) {
          if (i == j) {
            continue;
          }
          
          int[] other = persons.get(j);
          
          if (current[0] < other[0] && current[1] < other[1]) {
            rank++;            
          }
        }
        
        sb.append(rank).append(" ");
      }
      
      bw.write(sb.toString().trim());
      bw.flush();
      br.close();
      bw.close();
  }
}