import java.util.Arrays;

public class ParkingDilema {

    /**
     * Returns the minimum roof length that covers at least k cars.
     *
     * Approach: sort the positions, then slide a window of size k across
     * the sorted array. The roof length for each window is
     * cars[i+k-1] - cars[i] + 1. Return the minimum.
     *
     * Time: O(n log n)   Space: O(1) extra
     */
    public static long carParkingRoof(long[] cars, int k) {
        Arrays.sort(cars);
        long minRoof = Long.MAX_VALUE;
        for (int i = 0; i <= cars.length - k; i++) {
            long roofLen = cars[i + k - 1] - cars[i] + 1;
            minRoof = Math.min(minRoof, roofLen);
        }
        return minRoof;
    }

    public static void main(String[] args) {
        // Example: n=4, cars=[6,2,12,7], k=3  →  expected answer: 6
        long[] cars = {6, 2, 12, 7};
        int k = 3;
        System.out.println(carParkingRoof(cars, k)); // 6
    }
}
