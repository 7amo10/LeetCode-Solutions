import java.util.HashMap;
import java.util.Map;
public class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freqMap = new HashMap<>();
        
        for (String str : arr) {
            freqMap.put(str, freqMap.getOrDefault(str, 0) + 1);
        }
        
        int count = 0;
        for (String str : arr) {
            if (freqMap.get(str) == 1) {
                count++;
                if (count == k) {
                    return str;
                }
            }
        }
        return "";
    }
}