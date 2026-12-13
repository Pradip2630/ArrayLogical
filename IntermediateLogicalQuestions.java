
package com.soft.arrayBasics50;

import java.util.Iterator;

public class IntermediateLogicalQuestions {

    // Q31. Left Rotate an Array by One Position
    public void Q31() {

        System.out.println("========================");

        int arr[] = {10, 20, 30, 40, 50};
        int first = arr[0];

        for(int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = first;

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    // Q32. Right Rotate an Array by One Position
    public void Q32() {

        System.out.println("========================");

        int arr[] = {10, 20, 30, 40, 50};
        int last = arr[arr.length - 1];

        for(int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }

        arr[0] = last;

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    // Q33. Reverse an Array
    public void Q33() {

        System.out.println("========================");

        int arr[] = {10, 20, 30, 40, 50};
        int temp;

        for(int i = 0; i < arr.length / 2; i++) {

            temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        for(int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }

    // Q34
    public void Q34() {

        System.out.println("========================");

    }

    // Q35. Find the Pair with a Given Sum
    public void Q35() {

        System.out.println("========================");

        int arr[] = {2, 4, 6, 8, 10};
        int target = 12;

        for(int i = 0; i < arr.length; i++) {

            for(int j = i + 1; j < arr.length; j++) {

                if(arr[i] + arr[j] == target) {
                    System.out.println("(" + arr[i] + ", " + arr[j] + ")");
                }
            }
        }
    }

    // Q36. Difference Between Adjacent Elements
    public void Q36() {

        System.out.println("========================");

        int arr[] = {10, 20, 35, 50, 70};

        for(int i = 0; i < arr.length - 1; i++) {

            int diff = arr[i + 1] - arr[i];
            System.out.println(diff);
        }
    }

    // Q37
    public void Q37() {
    	int arr[]= {7,1,5,3,6,4};
    	for (int i = 0; i < arr.length; i++) {
			
    		int diff=arr[i+1]-arr[i];
    		if(dff)
    		
		}

        System.out.println("========================");

    }

    // Q38
    public void Q38() {

        System.out.println("========================");
        int arr1[]= {10,20,30};
        int arr2[]= {10,20,30};
        for (int i = 0; i < arr1.length; i++) {
			
        	for (int j = 0; j < arr1.length; j++) {
				  if(arr1[i]==arr2[i])
				  {
					  
				  }
			}
        	System.out.println("Equals array");
		}

    }

    // Q39
    public void Q39() {

        System.out.println("========================");

    }

    // Q40
    public void Q40() {

        System.out.println("========================");

    }

    // Main Method
    public static void main(String[] args) {

        IntermediateLogicalQuestions q = new IntermediateLogicalQuestions();

        q.Q31();
        q.Q32();
        q.Q33();
        q.Q35();
        q.Q36();
        //q.Q37();
        q.Q38();
    }
}
