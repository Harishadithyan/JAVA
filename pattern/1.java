import java.util.Scanner;

public class Main{
    static Scanner scan=new Scanner(System.in);
    public static void main(String[] args){
        int rum=scan.nextInt();
        pattern11(rum);
    }
    static void pattern1(int n){
        for (int row=0;row<=n;row++){
            for(int col=0;col<=4;col++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    static void pattern2(int n){
        for(int row=0;row<n;row++){
          for(int col=0;col<=row;col++){
            System.out.print("*"); 
          }   
           System.out.println("");
        }
    }
    // pattern 3 n-row+1
    static void pattern3(int n){
        for(int row=n;row>=0;row--){
          for(int col=0;col<=row;col++){ 
            System.out.print("*"); 
          }   
           System.out.println("");
        }
    }
    static void pattern4(int n){
        for(int row=1;row<n;row++){
          for(int col=1;col<=row;col++){
            System.out.print(col); 
          }   
           System.out.println("");
        }
    }
    static void pattern5(int n){
        for(int row=1;row<=n;row++){
            for(int col=0;col<row;col++){
                System.out.print("*");
            }
            System.out.println("");
        }
        for(int row=1;row<=n;row++){
            for(int col=0;col<n-row+1;col++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    static void pattern6(int n){
        for(int row=1;row<=n+1;row++){
            for(int gap=0;gap<n-row+1;gap++){
                System.out.print(" ");
            }
            for(int col=1;col<row;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void pattern7(int n){
        for(int row=1;row<=n+1;row++){
            for(int gap=0;gap<row;gap++){
                System.out.print(" ");
            }
              for(int col=1;col<n-row+1;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void  pattern8(int n){
        for(int row=0;row<=n;row++){
            for(int gap=0;gap<n-row+1;gap++){
                System.out.print(" ");
            }
            for(int col=0;col<2*row+1;col++){
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    static void pattern9(int n) {
    for (int row = 0; row <= n; row++) {
        for (int gap = 0; gap < row; gap++) {
            System.out.print(" "); 
        }
        for (int col = 0; col < 2 * (n - row ) + 1; col++) {
            System.out.print("*"); 
        }
        System.out.println("");
    }
}
 static void  pattern10(int n){
        for(int row=0;row<=n;row++){
            for(int gap=0;gap<n-row;gap++){
                System.out.print(" ");
            }
            for(int col=0;col<row;col++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
 static void  pattern11(int n){
        for(int row=0;row<=n;row++){
            for(int gap=0;gap<row;gap++){
                System.out.print(" ");
            }
            for(int col=0;col<n-row;col++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    }
}