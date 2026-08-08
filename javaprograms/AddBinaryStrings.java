package com.edtech.javaprograms;
import java.util.*;
public class AddBinaryStrings{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String a=sc.next(),b=sc.next();
		System.out.println(Integer.toBinaryString(Integer.parseInt(a,2)+Integer.parseInt(b,2)));
		sc.close();
		}}