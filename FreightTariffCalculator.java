
public class FreightTariffCalculator {
    public static void main(String[] args) {

        char zone = 'E';
        double weight = 60;

        boolean hazardous = true;
        boolean priority = true;

        double rate = 0;

        // Find zone rate
        switch (zone) {
            case 'N':
                rate = 12;
                break;

            case 'S':
                rate = 15;
                break;

            case 'E':
                rate = 18;
                break;

            case 'W':
                rate = 14;
                break;

            default:
                System.out.println("Invalid Zone");
                return;
        }

        // Calculate base charge
        double base = weight * rate;

        // Calculate heavy fee
        double heavyFee = 0;

        if (weight > 50) {
            heavyFee = base * 0.10;
        }

        // Calculate hazard fee
        double hazardFee = 0;

        if (hazardous) {
            hazardFee = 500;
        }

        // Calculate combined charge
        double total = base + heavyFee + hazardFee;

        // Apply priority multiplier
        if (priority) {
            total = total * 1.25;
        }

        // Display output
        System.out.printf("Zone Base Charge  : Rs %.2f%n", base);
        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyFee);
        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardFee);
        System.out.printf("Priority Total    : Rs %.2f%n", total);
    }
}
