package h2;
import java.util.Arrays;

public class H2_main {
    public static void main(String[] args) {

    }

    public static int[] change(int[] a, int[] b, int start, int end){
        int temp[] = {};

        if(start < end && Arrays.compare(a, b) != 0){
            temp = Arrays.copyOfRange(a, 0, a.length);
        }

        if(end > start && Arrays.compare(a, b) == 0){
            Arrays.sort(a);
            temp = Arrays.copyOfRange(a, start, end);
        }
        return temp;
    }
}
