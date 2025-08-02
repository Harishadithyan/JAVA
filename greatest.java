import java.util.*;

public class Solution {
    public static void main(String[] args) {
        int a=20,b=20,c=30;
        if(a>b && b>c){
            System.out.print("a is greater");
        }else if(b>a && a>c){
            System.out.print("b is greater");
        }else{
            System.out.print("c is greater");
        }
    }
}

