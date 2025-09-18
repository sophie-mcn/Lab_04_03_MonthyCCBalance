//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    double cardBalance = 5000;
    final double INTEREST_RATE = 0.17;

    double month1 = cardBalance + (cardBalance * INTEREST_RATE);
        System.out.println("The balance after 1 month is: " + month1);

    double month2 = month1 + (month1 * INTEREST_RATE);
        System.out.println("The balance after 2 months is: " + month2);



    }
}