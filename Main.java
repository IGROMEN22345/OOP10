public class Main {
    public static void main(String[] args) {
        UserRegistry registry = new UserRegistry();

        System.out.println("=== Тестування реєстрації ===");
        registry.registerUser("alex_99", "pass123");
        registry.registerUser("olena_smart", "qwerty");
        registry.registerUser("admin", "admin777");

        registry.registerUser("alex_99", "other_password");

        System.out.println("\n=== Перевірка унікальної кількості ===");
        registry.printTotalUniqueUsers();

        System.out.println("\n=== Тестування аутентифікації (Входу) ===");
        registry.loginUser("olena_smart", "qwerty");
        registry.loginUser("alex_99", "wrong_pass");
        registry.loginUser("hacker", "any_pass");

        System.out.println("\n=== Перевірка реєстрації конкретних імен ===");
        System.out.println("Чи зареєстрований 'admin'? " + registry.isUserRegistered("admin"));
        System.out.println("Чи зареєстрований 'ghost'? " + registry.isUserRegistered("ghost"));

        System.out.println("\n=== Виведення початкового списку ===");
        registry.displayAllUsers();

        System.out.println("\n=== Тестування виходу (Logout) та видалення (Remove) ===");
        registry.logoutUser(2);
        registry.removeUser(1);

        System.out.println("\n=== Кінцевий стан системи ===");
        registry.printTotalUniqueUsers();
        registry.displayAllUsers();
    }
}