package labpg;

import java.util.*;

public class mat {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the integer value");
        int n = sc.nextInt();

        int mat1[][] = new int[n][n]; 
        int mat2[][] = new int[n][n];
        int rev[][] = new int[n][n];

        System.out.println("enter the values of matrix1");
        for (int i =0; i<n; i++)
            for (int j = 0; j<n; j++)
                mat1[i][j] = sc.nextInt();
            

       System.out.println("enter the values of matrix2"); 
        for (int i =0; i<n; i++)
            for (int j = 0; j<n; j++)
                mat2[i][j] = sc.nextInt();
         

        for (int i =0; i<n; i++)
            for (int j = 0; j<n; j++)
                rev[i][j] = mat2[i][j]+mat1[i][j];
                System.out.println("sum of matrix");
          

         for (int i =0; i<n; i++){
            for (int j = 0; j<n; j++)
                System.out.println(rev[i][j]+"\t");
                System.out.println("\n");
        }
        sc.close();    
    }
    
}
