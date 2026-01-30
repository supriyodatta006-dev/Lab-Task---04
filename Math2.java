public class Math2 {
    public static void main(String[] args) {
        int x = 2;
        int y = 8;
        float z = 4.6f;

        //Math.pow() method Showing the power of a number
        System.out.println(Math.pow(x, y));

        //Math.round() method Rounding the floating point number to nearest integer
        System.out.println(Math.round(z));

        //Math.ceil() method Rounding the floating point number upwards to its nearest integer
        System.out.println(Math.ceil(z));

        //Math.floor() method Rounding the floating point number downwards to its nearest integer
        System.out.println(Math.floor(z));

        //Math.random() method Generating a random number between 0 and 100
        System.out.println((int)(Math.random() * 101));
    }
}
