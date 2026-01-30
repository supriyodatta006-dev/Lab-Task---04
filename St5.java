public class St5 {
    public static void main(String[] args) {

        // Showing charAt() method
        String txt = "Supriyo Datta";
        System.out.println("Character at index 0 is: " + txt.charAt(0));
        System.out.println("Character at index 5 is: " + txt.charAt(5));

        // Showing equals() method
        String txt1 = "Hello";
        String txt2 = "Hello";
        String txt3 = "Greetings";
        String txt4 = "Great things";
        System.out.println(txt1.equals(txt2));
        System.out.println(txt3.equals(txt4));

        // Showing trim() method
        String txt5 = "   Wlcome to USTC   ";
        System.out.println("Before: [" + txt5 + "]");
        System.out.println("After:  [" + txt5.trim() + "]");
    }
}