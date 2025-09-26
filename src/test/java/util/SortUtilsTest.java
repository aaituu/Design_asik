package util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import com.example.util.SortUtils;

public class SortUtilsTest {

    @Test
    public void testSwap() {
        int[] arr = {1, 2};
        SortUtils.swap(arr, 0, 1);
        assertArrayEquals(new int[]{2,1}, arr);
    }

    @Test
    public void testSwapSameIndex() {
        int[] arr = {1, 2};
        SortUtils.swap(arr, 0, 0);
        assertArrayEquals(new int[]{1,2}, arr);
    }

    @Test
    public void testPartition() {
        int[] arr = {3, 1, 2};
        int pivotIndex = SortUtils.partition(arr, 0, arr.length - 1);
        assertTrue(pivotIndex >= 0 && pivotIndex < arr.length);
    }

    @Test
    public void testShuffle() {
        int[] arr = {1,2,3,4,5};
        SortUtils.shuffle(arr);
        assertEquals(5, arr.length);
        // Check all elements are still present
        java.util.Arrays.sort(arr);
        assertArrayEquals(new int[]{1,2,3,4,5}, arr);
    }

    @Test
    public void testGuardNull() {
        assertThrows(IllegalArgumentException.class, () -> SortUtils.guard(null));
    }
}
