public class profit{
    public static void main(String[] args){
        int production=1000,price=2,profit=1,sunday=100;
        int total_profit=production*price;
        int pro=(total_profit-production)-sunday;
        System.out.print("profit: "+ pro);
    }
}