package com.sk.arrays;

import java.util.Scanner;

public class Jagged2DArray_D2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number of classes that is 1st-D length");
		String arr[][] = new String[sc.nextInt()][];
		
		for(int i = 0; i <= arr.length - 1; i++) {
			System.out.println("Enter number of students for class " + i + "that is 2nd-D length for 1st-D " + i);
			arr[i] = new String[sc.nextInt()];
		}
		sc.nextLine();
		for(int i = 0; i <= arr.length - 1; i++) {
			for (int j = 0; j <= arr[i].length - 1; j++) {
				System.out.println("Enter the names of class " + i + " Students " + j);
				arr[i][j] = sc.nextLine();
			}
		}
		
		System.out.println("Array Contents are...");
		for(int i = 0; i <= arr.length - 1; i++) {
			System.out.print("[ ");
			for(int j = 0; j <= arr[i].length - 1; j++) {
				System.out.print(arr[i][j]);
				if(j != arr[i].length - 1) {
					System.out.print(", ");
				}
			}
			System.out.println(" ]");
		}
	}
}
