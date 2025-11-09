/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exame2023q1;

/**
 *
 * @author marco
 */
public class Exame2023Q1 {

    public static void main(String[] args) {
                
      double [] [] sales ={{800000, 1500000, 2000000},
                            {700000, 1200000, 1600000}}; // 2D array to hold tickets sales 
        
        String []Estate={"Joe Bloggs","Jane Doe"}; 
        
         System.out.println("\n Movie Ticket Sales Report - 2024" );
        System.out.println(" \t\t JAN\t\tFEB \t\t\tMAR" ); //print the months the sales happen
       System.out.println("------------------------------------------------------------" );    
        for ( int row= 0; row < sales.length;row++)
        {
            System.out.print(Estate[row] + "\t"); // print the movies name in rows

          for ( int col= 0; col < sales[row].length;col++) // print the tickes valeus per coloumn 
              {
                  System.out.print("R"+sales [row][col] + "\t\t"  );  
              }
               System.out.println();  
        }
          EstateAgent agentCalculator = new EstateAgent();
        double[] totalSales = new double[Estate.length];
        
        for (int i = 0; i < Estate.length; i++) {
            totalSales[i] = agentCalculator.EstateAgentSales(sales[i]);
            System.out.printf("Total property sales for %s = R %,.0f%n", 
                            Estate[i], totalSales[i]);
        }
        
        System.out.println();
        
        
        
        
        // SEPARATE CALCULATION: Sales commission using EstateAgent class
        for (int i = 0; i < Estate.length; i++) {
            double commission = agentCalculator.EstateAgentCommission(totalSales[i]);
            System.out.printf("Sales Commission for %s = R %,.0f%n", 
                            Estate[i], commission);
        }
        
        System.out.println();
        
        // Determine top performing agent using EstateAgent class
        int topAgentIndex = agentCalculator.TopEstateAgent(totalSales);
        System.out.println("Top performing estate agent: " + Estate[topAgentIndex]);
    }
}
