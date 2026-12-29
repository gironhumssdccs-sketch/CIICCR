package Task8;
public class Task8{

    public static int sumAll(int... numbers) {
        int total = 0;
        for(int n : numbers) {
            int cumulative = 0;
            for (int i = 1; i <= n; i++){
                cumulative +=i;
            }
        System.out.println(n+" cumulative sum = " +cumulative);
        total += n;
        }
        return total;
    }
    public static void main(String[] args) {
        int result =sumAll(4,5,10);
        System.out.println("Sum of all parameters: " + result);
    }
}