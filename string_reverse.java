

public class Main{
    public static void main(String[] args){
        String text="Alphabet";
        String reversed="";
        int len=text.length();
        for(int i=len-1;i>=0;i--){
            reversed+=text.charAt(i);
        } 
        System.out.print(reversed);
}
}