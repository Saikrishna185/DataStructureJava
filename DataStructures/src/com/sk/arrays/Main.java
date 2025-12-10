package com.sk.arrays;

public class Main {
	public static void main(String[] args) {
		int sum = 0;
		for(int i = 0; i <= args.length-1; i++) {
			sum += Integer.parseInt(args[i]);
		}
		System.out.println(sum);
	}
}
