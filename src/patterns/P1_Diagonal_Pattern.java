package patterns;

import java.util.Scanner;

public class P1_Diagonal_Pattern {
	
	
	public static void main(String[] args) {
		Scanner scn =new Scanner(System.in);
		System.out.print("Please enter number\t:");
		int n =scn.nextInt();
		
		for(int i =0;i<n;i++) {
			for(int j=0;j<n;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		//this loop for  space between two programs
		
		for(int i =0;i<5;i++) {
			System.out.println();
		}
		
		
		for(int i =0;i<n ;i++) {
			for(int j =0;j<n ;j++) {
				if(i==j) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
			
			}
			System.out.println();
		}
		
		
		System.out.println("\n\n\n\n");
		System.out.println("hai");
		
	}
	
	

}
