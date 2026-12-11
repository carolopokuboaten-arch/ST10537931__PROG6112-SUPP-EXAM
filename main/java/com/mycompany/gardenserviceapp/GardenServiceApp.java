
package com.mycompany.gardenserviceapp;

/**
 *
 * @author Carol
 */
public class GardenServiceApp {
    public static void main(String[] args) {
    
        // Single-dimensional arrays: row and column headings
        String[] months = {"JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY", "JUNE"};

        // Two-dimensional array: each row is a month, each column is the number of customers
        int[][] customers = {
            {90},   // JANUARY
            {15},   // FEBRUARY
            {50},   // MARCH
            {25},   // APRIL
            {55},   // MAY
            {91}    // JUNE
        };

        // Work through the interface
        GardenService gs = new GardenService();
        int max = gs.GetTotalCustomers();
        double averages = gs.GetAverageCustomers();
        String most = gs.GetMostCustomersByMonth();
        
        
        
        // Print the report
        System.out.println("GARDEN SERVICE REPORT - 2026");
        System.out.println("**************************************************");

        // Header row from the months array
        System.out.printf("%-10s", "");
        for (String month : months) {
            System.out.printf("%-12s", month);
        }
        System.out.println();

        // Data rows: months, then number of customers 
        for (int row = 0; row < customers.length; row++) {
            System.out.printf("%-10s", months[row]);
            // FIXED: Loop through the columns of the specific row
            for (int col = 0; col < customers[row].length; col++) {
                System.out.printf("%-12d", customers[row][col]);
            }
            System.out.println();
        }

        System.out.println("--------------------------------------------");

        // Results come from the class methods
        System.out.println("TOTAL CUSTOMERS:      " + gs.totalCustomers(customers));
        System.out.printf("AVERAGE CUSTOMERS: %.0f%n", gs.averageCustomers(customers));
        System.out.println("MOST CUSTOMERS BY MONTH:  " + gs.mostCustomers(customers));
    }
}