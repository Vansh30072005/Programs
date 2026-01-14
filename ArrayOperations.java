package in.Vanshcoding;

public class ArrayOperations {
    public static void main(String[] args) {
        ArrayOperations opr = new ArrayOperations(new int[] { 1, 3, 5, 9 });
        ArrayOperations.statistics statistics = opr.new statistics();
        System.out.println(statistics.mean());
    }

    private int[] numbers;

    public ArrayOperations(int[] numbers) {
        this.numbers = numbers;
    }

    private class statistics {
        double mean() {
            double sum = 0;
            for (int number : numbers) {
                sum += number;
            }
            return sum / numbers.length;
        }

        double median() {
            return 0;
        }
    }

}
