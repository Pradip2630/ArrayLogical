package com.soft.arrayBasics50;

public class Q1_Q10 {
	
	
	public void Q1()
	{
		
		int[] arr= {10,20,30,40,50};
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
	}
	
	public void Q2()
	{
		System.out.println("=================");
		int[] arr= {10,20,30,40,50};
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+" ");
		}
		
	}
	
	public void Q3()
	{
		System.out.println("\n=====================");
		int[] arr= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
			
		}
		System.out.println("Sum="+sum);
		
	}
	
	public void Q4()
	{
		System.out.println("=============================");
		int[] arr= {10,20,30,40,50};
		int count=0;
		int sum=0;
		int avg=0;
		for(int i=0;i<arr.length;i++)
		{
	      count++;
	      sum=sum+arr[i];
	      avg=sum/count;
	      
			
		}
		System.out.println(count);
		System.out.println(sum);
		System.out.println("Average of the array is="+ avg);
		
		
		
	}
	
	public void Q5()
	{
		System.out.println("============================");
		int[] arr= {15,45,12,89,32};
		int max=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
		}
		System.out.println("Max is="+max);
	}
	
	public void Q6()
	{
		System.out.println("===================");
		int[] arr= {45,12,89,5,32};
		int sm=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<sm) {
				sm=arr[i];
			}
		}
		System.out.println("small="+sm);
	}
	
	public void Q7()
	{
		System.out.println("=================");
		int arr[]={12, 7, 9, 20, 15, 8, 4};
		int sumcount=0;
		int oddcount=0;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				sumcount++;
			}
			 count=arr.length;
			oddcount=count-sumcount;
			
		}
		System.out.println("Toatal Even num is="+sumcount);
		System.out.println("Toatal Odd num is="+oddcount);
	
	}
	
	public void Q8()
	{
		System.out.println("===================");
	    int [] arr= {10, -5, 20, -8, 0, 15, -3};
	    int positivecount=0;
	    int count=0;
	    int negativecount=0;
	    for(int i=0;i<arr.length;i++)
	    {
	    	if(arr[i]>=0)
	    	{
	    		positivecount++;
	    	}
	    	 count=arr.length;
	    	 negativecount=count-positivecount ;
	    	 
	    }
	    System.out.println("Positivr="+positivecount);
	    System.out.println("Negative="+negativecount);
	}
	
	public void Q9()
	{
		System.out.println("======================");
		int [] arr= {10, 20, 30, 40, 50};
		int element=30;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==element)
			{
				System.out.println("Element found");
			}
			
			
			
		}
		
	}
	
	public void Q10()
	{
		System.out.println("=========================");
		int[] arr={10, 20, 10, 30, 10, 40};
		int search=10;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
			{
				count++;
			}
		}
		System.out.println("count="+count);
		
	}
	public static void main(String[] args) {
		Q1_Q10 Q=new Q1_Q10();
		Q.Q1();
		Q.Q2();
		Q.Q3();
		Q.Q4();
		Q.Q5();
		Q.Q6();
		Q.Q7();
		Q.Q8();
		Q.Q9();
		Q.Q10();
	}

}
