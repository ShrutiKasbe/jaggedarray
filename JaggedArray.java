package scarray2;

public class JaggedArray 
{
	public static void main(String[] args) {
		int A[][];
		A= new int [3][];
		A[0]=new int[3];
		A[1]= new int[8];
		A[2]= new int [2];
		
//		Storing an element
//		int A[][]= {
//				{1,2,3},
//				{2,3,4,5,7,8,9},
//				{3,4}
//				};
		
		
		 for(int[] x: A)
		 {
			 for(int y :x)
			 {
				 System.out.print(y +" ");
			 }
			 System.out.println();
			 
		 }
	}

}
