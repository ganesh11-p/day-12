package com.codegnan.Array;

import java.util.Scanner;

public class simpleArray {

	public static void main(String[] args) {
		   /* int[][] a = {{120,100,45},{80,90,110}};
		    for (int i = 0; i<a.length;i++) {
		    	for(int j=0;j<a[i].length;j++) {
		    		System.out.print(a[i][j]+" ");
		    	}
		    System.out.println();
		    }
		    System.out.println("Enhance for loop");
		    for(int[] row:a) {
		    	for (int x:row) {
		    		System.out.print(x+" ");
		    	}
		    	System.out.println();*/
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no of rows");
		int row = sc.nextInt();
		
		System.out.println("Enter no of coloumns");
		int column = sc.nextInt();
		
		int[][] arr = new int[row][column];
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<column;j++) {
				System.out.println("Elements[][]");
				arr[i][j] = sc.nextInt();
			}
		    }
		
		for(int[] rows:arr) {
	    	for (int x:rows) {
	    		System.out.print(x+" ");
	    	}
	    	System.out.println();
	}

}
}
