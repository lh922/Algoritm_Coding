import java.util.*;
import java.io.*;

class Solution {
    public String solution(String str1, String str2) {
        char[] chr1 = str1.toCharArray();
        char[] chr2 = str2.toCharArray();
        
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < str1.length(); i++) {
            sb.append(chr1[i]).append(chr2[i]);
        }
        
        return sb.toString();
    }
}