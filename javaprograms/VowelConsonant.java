package com.edtech.javaprograms;
import java.util.*;
public class VowelConsonant{public static void main(String[] args){Scanner sc=new Scanner(System.in);char c=sc.next().charAt(0);System.out.println("aeiouAEIOU".indexOf(c)>=0?"Vowel":"Consonant");sc.close();}}