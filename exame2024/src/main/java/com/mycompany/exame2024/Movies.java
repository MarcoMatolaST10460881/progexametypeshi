package com.mycompany.exame2024;


public class Movies {

    public static void main(String[] args) {
        
        int [] [] tickets ={{3000, 1500, 1700},
                            {3500, 1200, 1600}}; // 2D array to hold tickets sales 
        
        String []Movies={"Napoleon","Oppenheimer"}; // single array to hold  the names of the movies 
        
       
        
         //Print a formatted report
        System.out.println("\n Movie Ticket Sales Report - 2024" );
        System.out.println(" \t\t JAN\t\t FEB \t\t MAR" ); //print the months the sales happen
       System.out.println("------------------------------------------------------------" );    
        for ( int row= 0; row < tickets.length;row++)
        {
            System.out.print(Movies[row] + "\t"); // print the movies name in rows

          for ( int col= 0; col < tickets[row].length;col++) // print the tickes valeus per coloumn 
              {
                  System.out.print(tickets [row][col] + "\t\t"  );  
              }
               System.out.println();  
        }
        System.out.println("------------------------------------------------------------" );    
         MovieTickets mt = new MovieTickets();

        int[] totals = mt.TotalMovieSales(tickets);
        String topMovie = mt.TopMovie(Movies, tickets);

      for (int i = 0; i < Movies.length; i++) {
    System.out.println(Movies[i] + ": " + totals[i]);
}
        System.out.println("Top Performing Movie: " + topMovie);
    }
}
