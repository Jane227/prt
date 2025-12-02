//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Starting program...");
        methodOne();
        methodTwo();
        greetingInMyLanguage();
        System.out.println("Done.");
    }
    public static void methodOne() {
        System.out.println("branchA version of methodOne");
    }

    public static void methodTwo() {
        System.out.println("branchB version of methodTwo");
    }
    public static void greetingInMyLanguage() {
        System.out.println("Ndeewo, a bụ m ezigbo onye Java!");
    }
}

