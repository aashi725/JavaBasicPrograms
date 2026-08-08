package com.edtech.javaprograms;
import java.util.*;
public class LCM{public static void main(String[] args){Scanner sc=new Scanner(System.in);int a=sc.nextInt(),b=sc.nextInt(),m=Math.max(a,b);while(true){if(m%a==0&&m%b==0){System.out.println(m);break;}m++;}sc.close();}}