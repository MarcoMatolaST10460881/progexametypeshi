/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exame2023q1;

/**
 *
 * @author marco
 */
public class EstateAgent implements IEstateAgent {
    
    @Override
    public double EstateAgentSales(double[] propertySales) {
        double total = 0;
        for (double sale : propertySales) {
            total += sale;
        }
        return total;
    }
    
    @Override
    public double EstateAgentCommission(double propertySales) {
        return propertySales * 0.02; // 2% commission
    }
    
    @Override
    public int TopEstateAgent(double[] totalSales) {
        int topIndex = 0;
        double maxSales = totalSales[0];
        
        for (int i = 1; i < totalSales.length; i++) {
            if (totalSales[i] > maxSales) {
                maxSales = totalSales[i];
                topIndex = i;
            }
        }
        return topIndex;
    }
}