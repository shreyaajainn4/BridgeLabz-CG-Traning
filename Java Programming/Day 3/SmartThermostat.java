
//Ques 9
public class SmartThermostat {
    public static void main(String[] args) {
        char season = 'S';
        int temp = 26;
        String mode;
        switch (season) {
            case 'S':
                if (temp > 28)
                    mode = "High Cool";
                else if (temp >= 23)
                    mode ="Eco Cool";
                else
                    mode ="Fan Only";
                break;
            case 'W':
                if (temp < 16)
                    mode ="High Heat";
                else if (temp <= 22)
                    mode ="Eco Heat";
                else
                    mode ="Fan Only";
                break;
            default:
                mode ="Invalid Season";
                break;
        }
        System.out.println("Mode:" + mode);
    }
}
