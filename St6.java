public class St6 {
    public static void main(String[] args) {
        // Showing concatenation of a string using '+'
        String name = "Supriyo";
        int age = 22;
        System.out.println("My name is " + name + " and I am " + age + " years old.");

        // Showing concatenation of a string using concat() method
        String a = "I ";
        String b = "am a student of ";
        String c = "USTC.";
        String result = a.concat(b).concat(c);
        System.out.println(result);
    }
}
