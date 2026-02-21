import com.sun.jdi.IntegerValue;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.PriorityQueue;

public class AppleDivision {
    public static void main(String[] args) throws IOException {
        var  br = new BufferedReader(new InputStreamReader(System.in));
        var lens = br.readLine();
        long[] arr = Arrays.stream(br.readLine().split(" "))
                .mapToLong(Long::parseLong)
                .toArray();
        Arrays.sort(arr);
        long total = 0;
        for (int i = arr.length-1; i >= 0; i--) {
            total += arr[i];
        }

        System.out.println(findMinDiff(0, 0, arr, 0));
    }

    public static long findMinDiff(long a, long b, long[] arr, int i) {
        if (i >= arr.length) {
            return Math.abs(a-b);
        }

        long adda = findMinDiff(a+arr[i], b, arr, i+1);
        long addb = findMinDiff(a, b+arr[i], arr, i+1);

        return Math.min(adda, addb);
    }
}
