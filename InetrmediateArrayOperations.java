package com.soft.arrayBasics50;

public class InetrmediateArrayOperations {
	
	public void Q21()
	{
		int arr[]={10, 20, 10, 30, 20, 40};
		
		for(int i=0;i<arr.length;i++)
		{
			int count=0;
			for(int j=0;j<i;j++)
			{
				if(arr[i]==arr[j])
				{
					count++;
					break;
				}
				
			}
			if(count==0)
			{
				System.out.println(arr[i]);
			}

		}
		
		

		
		
		
	}
	public void Q22()
	{
		System.out.println("============================");
		int arr[]= {10, 20, 30, 10, 40, 20};
		for(int i=0;i<arr.length;i++)
		{
			
			for(int j=0;j<i;j++)
			{
				if(arr[i]==arr[j])
				{
					System.out.println(arr[i]);
				}
			}
		}
		
	}
	public void Q23()
	{
		System.out.println("============================");
		int arr[]={1, 2, 3, 4, 6, 7, 8, 9, 10};
		int sum=0;
		int num=10;
		int miss=0;
		int actualvalue=num*(num+1)/2;
		for(int i=0;i<arr.length;i++)
		{
			sum=sum+arr[i];
		}
		
		miss=actualvalue-sum;
		System.out.println(miss);
		
	}
	public void Q24()
	{
		System.out.println("============================");
		int arr[]={0, 5, 0, 3, 8, 0, 2};
		int arr1[]=new int[arr.length];
		int j=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				arr1[j]=arr[i];
				j++;
			}
			
		}
		for(int k=0;k<arr1.length;k++)
		{
			System.out.println(arr1[k]);
			
		}
		
		

		
	}
	public void Q25()
	{
		System.out.println("============================");
		int arr[]={5, 0, 3, 0, 8, 2};
		int arr1[]=new int[arr.length];
		int j=0;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==0)
			{
				count++;
			}
			
		}
		
		j=count;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]!=0)
			{
				arr1[j]=arr[i];
				j++;
			}
			
		}
		for(int i=0;i<arr1.length;i++)
		{
			System.out.println(arr1[i]);
		}

		
	}
	public void Q26()
	{
		System.out.println("============================");
		int arr[]= {1,2,3,4,5,6};
		int arr1[]= new int[arr.length];
		int j=0;
		int count=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				arr1[j]=arr[i];
				j++;
				count++;
			}
		}
		
		j=count;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2!=0)
			{
				arr1[j]=arr[i];
				j++;
			}
		}
		for(int i=0;i<arr1.length;i++)
		{
			System.out.println(arr1[i]);
		}
		
	}
	public void Q27()
	{
		System.out.println("============================");
		int arr[]= {10,20,30,40,50};
		int count=0;
		for(int i=0;i<arr.length-1;i++)
		{
			if(arr[i]<arr[i+1])
			{
				count++;
			}
		}
		if(count==arr.length-1)
		{
			System.out.println("sorted");
		}
		else
		{
			System.out.println("Not sorted");
		}
	}
	public void Q28()
	{
		System.out.println("============================");
		int arr[]= {10,20,10,30,20,10};
		int count10=0;
		int count20=0;
		int count30=0;
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==10)
			{
				count10++;
			}
			else if(arr[i]==20)
			{
				count20++;
			}
			else
			{
				count30++;
			}
		}
		System.out.println("count10="+count10);
		System.out.println("count20="+count20);
		System.out.println("count20="+count30);
		
		
	}
	public void Q29()
	{
		System.out.println("============================");
		int arr1[]= {10, 20, 30, 40};
		int arr2[]={30, 40, 50, 60};
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr2.length;j++)
			{
				if(arr1[i]==arr2[j])
				{
					System.out.println(arr1[i]);
				}
			}
		}
		
	}
	public void Q30()
	{
		System.out.println("============================");
		int arr1[]={10, 20, 30};
		int arr2[]={40, 50, 60};
		int arr3[]=new int[arr1.length+arr2.length];
		int j=0;
		for(int i=0;i<arr1.length;i++)
		{
			arr3[j]=arr1[i];
			j++;
		}
		for(int i=0;i<arr2.length;i++)
		{
			arr3[j]=arr2[i];
			j++;
		}
		for(int i=0;i<arr3.length;i++)
		{
			System.out.println(arr3[i]);
		}
		
	}
	
	
	public static void main(String[] args) {
		InetrmediateArrayOperations t=new InetrmediateArrayOperations();
		t.Q21();
		t.Q22();
		t.Q23();
		t.Q24();
		t.Q25();
		t.Q26();
		t.Q27();
		t.Q28();
		t.Q29();
		t.Q30();
		
	}

}
