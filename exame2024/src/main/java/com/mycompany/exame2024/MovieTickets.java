
package com.mycompany.exame2024;

public class MovieTickets implements IMovieTickets {
     // Method to calculate total movie sales
    
    @Override
      public int TotalMovieSales(int[] movieTicketSales) {
        return 0;
    }
public int[] TotalMovieSales(int[][] movieTicketSales) {
    int[] totals = new int[movieTicketSales.length];

    for (int i = 0; i < movieTicketSales.length; i++) {
        int sum = 0;
        for (int sale : movieTicketSales[i]) {
            sum += sale;
        }
        totals[i] = sum;
    }

    return totals;
}

    // Method to find the top performing movie
    @Override
     public String TopMovie(String[] movies, int[][] totalSales) {
   int topIndex = 0;
    int maxSales = 0;

    for (int i = 0; i < totalSales.length; i++) {
        int movieTotal = 0;

        // sum all sales for this movie
        for (int sale : totalSales[i]) {
            movieTotal += sale;
        }

        // check if this movie has the highest total
        if (movieTotal > maxSales) {
            maxSales = movieTotal;
            topIndex = i;
        }
    }

    return movies[topIndex];
}
}