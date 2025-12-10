package com.sk.arrays;

import java.util.Scanner;

public class Jagged3DArray_D3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the length of 1st-D array as School: ");
		String[][][] arr = new String[sc.nextInt()][][];
		
		for(int i = 0; i <= arr.length-1; i++) {
			System.out.println("Enter the length of 2nd-D array as Class for School " + i);
			arr[i] = new String[sc.nextInt()][];
		}
		
		for(int i = 0; i <= arr.length-1; i++) {
			for(int j = 0; j <= arr[i].length-1; j++) {
				System.out.println("Enter the length of 3rd-D array as Students for Class " + j + " and School " + i);
				arr[i][j] = new String[sc.nextInt()];
			}
		}
		sc.nextLine();
		for(int i = 0; i <= arr.length-1; i++) {
			for(int j = 0; j <= arr[i].length-1; j++) {
				for(int k = 0; k <= arr[i][j].length-1; k++) {
					System.out.println("Enter the names of Students " + k + " for Class " + j +" and School " + i);
					arr[i][j][k] = sc.nextLine();
				}
			}
		}
		
		for(int i = 0; i <= arr.length-1; i++) {
			System.out.print("{");
			for(int j = 0; j <= arr[i].length-1; j++) {
				System.out.print("[");
				for(int k = 0; k <= arr[i][j].length-1; k++) {
					System.out.print(arr[i][j][k]);
					if(k != arr[i][j].length-1) System.out.print(", ");
				}
				System.out.print("]");
				if(j != arr[i].length-1) System.out.print(", ");
			}
			System.out.println("}");
			if(i != arr.length-1) System.out.print(", ");
		}
	}
}
