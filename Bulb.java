import java.util.*;
class bulb{
    public int bulbSwitch(int n) {
        if (n == 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return (int) Math.sqrt(n);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the no of bulbs: ");
        int n = scanner.nextInt();
        bulb Main= new bulb();
        int result = Main.bulbSwitch(n);

        System.out.println("Number of bulbs that remain ON: " + result);
    }
}
