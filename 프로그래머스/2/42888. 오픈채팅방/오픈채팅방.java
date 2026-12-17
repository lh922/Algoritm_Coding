import java.util.*;

class Solution {
    static Map<String, String> userDB = new HashMap<>();
    static int resultSize = 0;
    
    void saveDB(String[] record) {
        for(String s : record) {
            String[] input = s.split(" ");
            String option = input[0];
            
            switch (option) {
                case "Enter":
                    String uid = input[1];
                    String nickname = input[2];
                    userDB.put(uid, nickname);
                    resultSize++;
                    break;
                case "Change":
                    uid = input[1];
                    nickname = input[2];
                    userDB.replace(uid, nickname);  
                    break;
                case "Leave":
                    resultSize++;
                    break;
                default:
                    break;
            }
        }
    }
    
    String[] loadResult(String[] record) {
        String[] result = new String[resultSize];
        int idx = 0;
        
        for(String s : record) {
            String[] input = s.split(" ");
            String option = input[0];
            String uid = input[1];
            
            switch(option) {
                case "Enter":
                    result[idx] = userDB.get(uid) + "님이 들어왔습니다.";
                    idx++;
                    break;
                case "Leave":
                    result[idx] = userDB.get(uid) + "님이 나갔습니다.";
                    idx++;
                    break;
                default:
                    break;
            }
        }
        
        return result;
    }
    
    public String[] solution(String[] record) {
        saveDB(record);
        
        return loadResult(record);
    }
}