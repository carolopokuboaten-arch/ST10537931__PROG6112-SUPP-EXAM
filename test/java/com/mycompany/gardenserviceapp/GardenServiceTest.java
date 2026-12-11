
package com.mycompany.gardenserviceapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Carol
 */
public class GardenServiceTest {
    
    public GardenServiceTest() {
    }
    



    
    private GardenService gs;
    private int[][] testCustomers;
    private String[] testMonths;

   

    @BeforeEach
    public void setUp() {
        //  test data before each test
        gs = new GardenService();
        
        testMonths = new String[]{"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE"};
        testCustomers = new int[][]{
            {90},   // JANUARY
            {15},   // FEBRUARY
            {50},   // MARCH
            {25},   // APRIL
            {55},   // MAY
            {91}    // JUNE
        };
    }

    @AfterEach
    public void tearDown() {
        gs = null;
        testCustomers = null;
        testMonths = null;
    }

    
    @Test
    public void testGetTotalCustomers() {
        System.out.println("Testing getTotalCustomers");
        int expectedResult = 326;
        int actualResult = gs.getTotalCustomers(testCustomers);
        
        assertEquals(expectedResult, actualResult, "The total customers should be 326.");
    }

    /**
     * Test of getAverageCustomers method, of class GardenService.
     * 326 / 6 = 54.3333...
     */
    @Test
    public void testGetAverageCustomers() {
        System.out.println("Testing getAverageCustomers");
        double expectedResult = 54.33;
        
        // We use a delta (0.01) here because comparing floating-point numbers exactly can be tricky
        double actualResult = gs.getAverageCustomers(testCustomers);
        
        assertEquals(expectedResult, actualResult, 0.01, "The average should be roughly 54.33.");
    }

    /**
     * Test of getMostCustomersByMonth method, of class GardenService.
     * The highest number is 91 in JUNE.
     */
    @Test
    public void testGetMostCustomersByMonth() {
        System.out.println("Testing getMostCustomersByMonth");
        String expectedResult = "JUNE (91)";
        String actualResult = gs.getMostCustomersByMonth(testCustomers, testMonths);
        
        assertEquals(expectedResult, actualResult, "The busiest month should be JUNE with 91 customers.");
    }
    
    /**
     * Edge case test: What happens if we pass an empty array?
     */
    @Test
    public void testEmptyData() {
        int[][] emptyData = {};
        
        assertEquals(0, gs.getTotalCustomers(emptyData), "Total should be 0 for empty data.");
        assertEquals(0.0, gs.getAverageCustomers(emptyData), "Average should be 0 for empty data.");
    }
}
    