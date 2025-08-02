import java.util.*;

public class Solution {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.print("Enter the mark:");
        int mark=input.nextInt();
        if(mark<=40){
            System.out.println("Fail");
        }else if(mark > 40 && mark <=60){
            System.out.println("Just Pass");
        }else if(mark > 60 && mark <=80){
            System.out.println("Just Pass");
        }else if(mark > 80 && mark <=100){
            System.out.println("Best");
        }
    }
}

