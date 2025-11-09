
package com.mycompany.exame2022;


public class Exame2022 {

    public static void main(String[] args) {
       int price [][]={{800000, 1500000, 2000000},
                          {700000, 1200000, 1600000},
                          {750000, 1300000, 1800000}};
       
       String provinces[]={"Gauteng","Natal","Cape"};
       
                System.out.println("\n Movie Ticket Sales Report - 2024" );
        System.out.println(" \t\t Flat\t\tTown House \t\tHouse" ); //print the months the sales happen
       System.out.println("------------------------------------------------------------" );    
        for ( int row= 0; row < price.length;row++)
        {
            System.out.print(provinces[row] + "\t\t"); // print the movies name in rows

          for ( int col= 0; col < price[row].length;col++) // print the tickes valeus per coloumn 
              {
                  System.out.print("R"+price [row][col] + "\t\t"  );  
              }
               System.out.println();  
        }
      for (int row = 0; row < price.length; row++) {
            int total = 0;
            for (int col = 0; col < price[row].length; col++) {
                total += price[row][col];
            }

            int average = total / price[row].length;
            System.out.println("Average property prices in " + provinces[row] + " = R "+ average);
        }
    }
}
