public class Task8 {
    public static void main(String[] args) {

        long total = calculateTotalsum(4,5,10);
        System.out.println("Total sum: " + total);
}
public static long calculateTotalsum(int ... number) {
    long sum = 0;
    for (int i : number) {
      if (i > 0) {
       long triangularNumber = (long) i * (i + 1) / 2;

       sum += triangularNumber;

       System.out.println("Parameter " + i + " cumulative sum: " + sum);
      }
    }
    return sum;
}
}