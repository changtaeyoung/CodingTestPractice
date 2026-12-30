import java.util.*;
import java.io.*;

public class Main {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int t = Integer.parseInt(br.readLine());
    
    Set<String> p = new HashSet<>();
    int emoticon = 0;
    for (int i = 0; i < t; i++) {
        String str = br.readLine();
        
        if (str.equals("ENTER")) {
            p = new HashSet<>();
        }
        else {
            if (!p.contains(str)) {
                p.add(str);
                emoticon++;
            }
        }
    }
    
    System.out.print(emoticon);
  }
}
