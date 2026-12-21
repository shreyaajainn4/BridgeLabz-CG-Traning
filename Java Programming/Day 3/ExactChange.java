
public class ExactChange {
    public static void main(String[] args) {

        int paid = 2000;
        int fare = 637;

        int change = paid - fare;

        System.out.println("Change Owed: Rs " + change);

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};

        for (int i = 0; i < denominations.length; i++) {

            int count = change / denominations[i];

            if (count > 0) {
                System.out.println(denominations[i] + " x " + count);
            }

            change = change % denominations[i];
        }
    }
}
