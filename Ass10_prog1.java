package com.index;

import java.util.Scanner;

public class Ass10_prog1 {
	static void reverse(int[] a,int start,int end) {
		while(start<end) {
			int temp = a[start];
			a[start]=a[end];
			a[end]=temp;
			start++;
			end--;
		}
	}
	
	static void rotate(int[] a,int k) {
		
		k=k%a.length;
		if(k==0) return;
		reverse(a,0,k-1);
		reverse(a,k,a.length-1);
		reverse(a,0,a.length-1);
	}

	public static void main(String[] args) {
		int[] a = {1,2,3,4,5};
		System.out.println("Original Array:");
        for (int x : a) {
            System.out.print(x + " ");
        }
        
		System.out.println();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the k value to be rotated left ");
		int k1 = sc.nextInt();
		rotate(a,k1);
		System.out.println("Array after right rotation:");
	        for (int x : a) {
	            System.out.print(x + " ");
	        }
		sc.close();
	}
}
