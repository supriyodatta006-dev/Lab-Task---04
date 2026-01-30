public class Ifelseif_1 {
    public static void main(String[] args) {
        int temp = 20;
        if (temp < 18) {
            System.out.println("Cold weather.");
        } else if (temp > 25) {
            System.out.println("Hot weather.");
        } else if (temp >= 18 && temp <= 25) {
            System.out.println("Rainy weather.");
        } else {
            System.out.println("Invalid input.");
        }
    }
}
