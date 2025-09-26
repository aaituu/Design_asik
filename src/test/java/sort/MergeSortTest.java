package sort;

import com.example.metrics.Metrics;
import com.example.sort.MergeSort;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import java.util.Random;

public class MergeSortTest {

    @Test
    void testRandomArray() {
        int[] array = new Random().ints(1000, 0, 10000).toArray();
        int[] expected = array.clone();
        Arrays.sort(expected);
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(expected, array);
    }

    @Test
    void testSmallArray() {
        int[] array = {5, 2, 9, 1, 5};
        int[] expected = {1, 2, 5, 5, 9};
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(expected, array);
    }

    @Test
    void testEmptyArray() {
        int[] array = {};
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(new int[]{}, array);
    }

    @Test
    void testSingleElement() {
        int[] array = {42};
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(new int[]{42}, array);
    }
}

    @Test
    void testDuplicates() {
        int[] array = {5, 5, 5, 5, 5};
        int[] expected = {5, 5, 5, 5, 5};
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(expected, array);
    }

    @Test
    void testReverseSorted() {
        int[] array = {9, 8, 7, 6, 5, 4, 3, 2, 1};
        int[] expected = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(expected, array);
    }

    @Test
    void testAlreadySorted() {
        int[] array = {1, 2, 3, 4, 5};
        int[] expected = {1, 2, 3, 4, 5};
        MergeSort.sort(array, new Metrics());
        assertArrayEquals(expected, array);
    }
