package com.soft.arrayBasics50;

public class BasicLogicBuilding {
	
	public void Q11()
	{
		
		int arr[]= {10, 25, 5, 40, 30};
		int max=arr[0];
		int smax=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				smax=max;
				max=arr[i];
			}
			else if(arr[i]>smax)
			{
				smax=arr[i];
			}
		}
		System.out.println("Max="+max);
		System.out.println("Smax="+smax);
	}
	public void Q12()
	{
		System.out.println("===================");
		int [] arr= {15, 5, 25, 10, 30};
		int min=arr[0];
		int smin=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				smin=min;
				min=arr[i];
			}
			else if(arr[i]<smin)
			{
				smin=arr[i];
			}
		}
		System.out.println("minimu is="+min);
		System.out.println("smin is="+smin);
		
	}
	
	
	public void Q13()
	{
		System.out.println("====================");
		int arr[]={10, 20, 30, 40};
		int arr1[] = new int[4];
		for(int i=0;i<arr.length;i++)
		{
			arr1[i]=arr[i];
			System.out.print(arr[i]+" ");
		
		}
		for(int j=0;j<arr.length;j++)
		{
			
			System.out.print(arr[j]+" ");
		}
			
	}
	public void Q14()
	{
		System.out.println("\n====================");
		int arr[]={1, 2, 3, 4, 5};
		for(int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]);
		}

		
	}
	public void Q15()
	{
		System.out.println("\n============================");
		int arr[]={10, 50, 20, 80, 30};
		int max=arr[0];
		int min=arr[0];
		int diff=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
			}
			else if(arr[i]<min)
			{
				min=arr[i];
			}
			
			
		}
		diff=max-min;
		System.out.println("diff="+diff);

	}
	public void Q16()
	{
		
		System.out.println("\n=========================");
		int arr[]={10, 30, 45, 20, 60, 15};
		int num=25;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>num)
			{
				count++;
			}
		}
		System.out.println("count="+count);
	}
	public void Q17()
	{
		System.out.println("============");
		int arr[]={10, 12, 25, 33, 40, 55};
		int num=5;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%5==0)
			{
				count++;
			}
		}
		System.out.println("count is ="+count);
	}
	public void Q18()
	{
		System.out.println("==================");
		int arr[]={10, 20, 30, 40, 50};
		int search=40;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==search)
			{
				System.out.println("index is="+i);
			}
		}
	}
	public void Q19()
	{
		System.out.println("================");
		int arr[]={10, 20, 30, 40, 50, 60};
		for(int i=0;i<arr.length;i++)
		{
			if(i%2==0)
			{
				System.out.println(arr[i]);
			}
		}
		
	}
	public void Q20()
	{
		System.out.println("================");
		int arr[]={10, 20, 30, 40, 50, 60};
		for(int i=0;i<arr.length;i++)
		{
			if(i%2!=0)
			{
				System.out.println(arr[i]);
			}
		}
		
	}
	
	
	
	public static void main(String[] args) {
		
		BasicLogicBuilding B=new BasicLogicBuilding();
		B.Q11();
		B.Q12();
		B.Q13();
		B.Q14();
		B.Q15();
		B.Q16();
		B.Q17();
		B.Q18();
		B.Q19();
		B.Q20();
	}

}
