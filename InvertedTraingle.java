package com.codegnan.Day13;

public class InvertedTraingle {
	
	    public static void main(String[] args) {
	        int n = 4; // number of rows
	        for (int i = 0; i < n; i++) {
	            for (int space = 0; space < i; space++) {
	                System.out.print("  ");
	            }
	            for (int j = i; j < n; j++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	    }
	}



