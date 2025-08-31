package app;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SeriesTest {
    private Series seriesManager;

    @BeforeEach
    void setup() {
        seriesManager = new Series();
        seriesManager.addSeries("101", "Extreme Sports", 12, 10);
    }

    @Test
    void TestSearchSeries() {
        SeriesModel found = seriesManager.getSeriesById("101");
        assertNotNull(found);
        assertEquals("Extreme Sports", found.getSeriesName());
    }

    @Test
    void TestSearchSeries_SeriesNotFound() {
        assertNull(seriesManager.getSeriesById("999"));
    }

    @Test
    void TestUpdateSeries() {
        assertTrue(seriesManager.updateSeriesById("101", "Extreme Sports 2026", 10, 12));
    }

    @Test
    void TestDeleteSeries() {
        assertTrue(seriesManager.deleteSeriesById("101"));
    }

    @Test
    void TestDeleteSeries_SeriesNotFound() {
        assertFalse(seriesManager.deleteSeriesById("888"));
    }

    @Test
    void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(seriesManager.isValidAge(12));
        assertTrue(seriesManager.isValidAge(2));
        assertTrue(seriesManager.isValidAge(18));
    }

    @Test
    void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        assertFalse(seriesManager.isValidAge(1));
        assertFalse(seriesManager.isValidAge(19));
    }
}
