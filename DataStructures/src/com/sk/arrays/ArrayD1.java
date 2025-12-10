package com.sk.arrays;

import java.util.Scanner;

public class ArrayD1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Length of the Array");
		float arr[] = new float[sc.nextInt()];
		for(int i = 0; i <= arr.length-1; i++) {
			System.out.println("Enter the heights of the Student " + i);
			arr[i] = sc.nextFloat();
		}
		
		System.out.print("Height of the Students: [ ");
		
		for(int i = 0; i <= arr.length-1; i++) {
			System.out.print(arr[i] + "feet");
			if(i!=arr.length-1) {
				System.out.print(", ");
			}
		}
		
		System.out.println(" ]");
		
		sc.close();

	}
}
