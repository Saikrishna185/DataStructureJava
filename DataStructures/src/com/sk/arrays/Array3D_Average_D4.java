package com.sk.arrays;

import java.util.Scanner;

public class Array3D_Average_D4 {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        
	        // TODO: Ask user for array dimensions and create the 3D array
	        
	        int depth = sc.nextInt();
	        int rows = sc.nextInt();
	        int columns = sc.nextInt();

	        int[][][] arr = new int[depth][rows][columns];

	        // TODO: Populate the array with user input

	        for(int i = 0; i <= arr.length-1; i++) {
	            for(int j = 0; j <= arr[i].length-1; j++) {
	                for(int k = 0; k <= arr[i][j].length-1; k++) {
	                    arr[i][j][k] = sc.nextInt();
	                }
	            }
	        }

	        // TODO: Calculate and print average of each 3D column

	        System.out.println("3D Array: ");
	        for(int i = 0; i <= arr.length-1; i++) {
	            System.out.println("Layer " + (i + 1) + ":");
	            for(int j = 0; j <= arr[i].length-1; j++) {
	                for(int k = 0; k <= arr[i][j].length-1; k++) {
	                    System.out.print(arr[i][j][k] + " ");
	                }
	                System.out.println();
	            }
	        }

	        for(int i = 0; i <= arr.length-1; i++) {
	            float avg;
	            for(int j = 0; j <= arr[i].length-1; j++) {
	                int sum = 0;
	                for(int k = 0; k <= arr[i][j].length-1; k++) {
	                    sum += arr[i][j][k];
	                }
	                avg = sum / columns;
	                System.out.println("Average of column (" + i + "," + j + "): " + avg);
	            }
	        }
	        
	        sc.close();
	 }
}

