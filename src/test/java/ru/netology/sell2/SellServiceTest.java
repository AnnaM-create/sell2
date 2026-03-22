package ru.netology.sell2;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SellServiceTest {

    private final SellService service = new SellService();

    private final long[] sampleSales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void testCalculateSum() {
        long expected = 180L;
        long actual = service.calculateSum(sampleSales);
        assertEquals(expected, actual);
    }

    @Test
    public void testCalculateAverage() {
        long expected = 15L;
        long actual = service.calculateAverage(sampleSales);
        assertEquals(expected, actual);
    }

    @Test
    public void testFindMaxSalesMonth() {
        int expected = 8;
        int actual = service.findMaxSalesMonth(sampleSales);
        assertEquals(expected, actual);
    }

    @Test
    public void testFindMinSalesMonth() {
        int expected = 9;
        int actual = service.findMinSalesMonth(sampleSales);
        assertEquals(expected, actual);
    }

    @Test
    public void testCountBelowAverage() {
        int expected = 5;
        int actual = service.countBelowAverage(sampleSales);
        assertEquals(expected, actual);
    }

    @Test
    public void testCountAboveAverage() {
        int expected = 5;
        int actual = service.countAboveAverage(sampleSales);
        assertEquals(expected, actual);
    }
}
