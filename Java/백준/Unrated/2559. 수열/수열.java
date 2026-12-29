import java.util.*;
import java.io.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int t = Integer.parseInt(st.nextToken());
    int range = Integer.parseInt(st.nextToken());
    
    int[] tem = new int[t];
    
    st = new StringTokenizer(br.readLine());
    for (int i = 0; i < t; i++) {
        tem[i] = Integer.parseInt(st.nextToken());
    }
    
    int max = Integer.MIN_VALUE, left = 0, right = range, sum = 0;
    
    for (int i = left; i < right; i++) {
        sum += tem[i];
    }
    
    if (sum > max) max = sum;
    
    while (right < tem.length) {
        sum += tem[right];
        right++;
        sum -= tem[left];
        left++;
        
        if (sum > max) max = sum;
    }
    
    System.out.print(max);
  }
}
