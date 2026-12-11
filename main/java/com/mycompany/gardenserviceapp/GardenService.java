package com.mycompany.gardenserviceapp;




/**
 *
 * @author Carol
 */
public  class GardenService  implements IGardenService{

  @Override
        public int GetTotalCustomers() {
            // Calculates the sum of all customers
     
        int total = 0;
        for (int[] month : customers) {
            for (int num : month) {
                total += num;
            }
        }
        return total;
    }
            

        @Override
        public double GetAverageCustomers() {
            
        int average = averageCustomers(Customers);
        int count = 0;
        
        for (int[] month : customers) {
            count += month.length;
        }
        
        if (count == 0) return 0;
        return (double) average / count;
    }

        @Override
        // Finds the highest number of customers in a single month
        public String GetMostCustomersByMonth() {
            
    
  int max = customers[0][0];
       for (int[] month : customers) {
            for (int num : month) {
                if (num > max) {
                    max = num;
                }
            }
        }
        return max;
        }

    int totalCustomers(int[][] customers) {
        int total = 0;
        for (int[] month : customers) {
            for (int num : month) {
                total += num;
            }
        }
        return total;
    }

    int averageCustomers(int[][] customers) {
        int average = averageCustomers(Customers);
        int count = 0;
        
        for (int[] month : customers) {
            count += month.length;
        }
        
        if (count == 0) return 0;
        return (int) ((double) average / count);
    }
    }

    int mostCustomers(int[][] customers) {
       int totalCustomers() int[][] = null customers
{
        int total = 0;
        for (int[] month : customers) {
            for (int num : month) {
                total += num;
            }
        }
        return total;
    }
}

   
