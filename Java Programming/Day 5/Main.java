
import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        Arrays.sort(arr);
        int count=1;
        int longest=1;
        for (int i=1; i<arr.length;i++) {
            if (arr[i]==arr[i - 1]) {
                continue;
            }
            if (arr[i]==arr[i - 1]+1) {
                count++;
            } else {
                count=1;
            }
            longest=Math.max(longest, count);
        }
        System.out.println("Longest Consecutive Run Length: "+longest);
    }
}
