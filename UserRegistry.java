import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Iterator;

public class UserRegistry {
    private HashSet<User> users;
    private int idCounter;

    public UserRegistry() {
        this.users = new HashSet<>();
        this.idCounter = 1;
    }

    public void registerUser(String login, String password) {
        User newUser = new User(idCounter, login, password);

        if (!users.add(newUser)) {
            System.out.println("Користувач [" + login + "] вже є у списку");
        } else {
            System.out.println("Користувач [" + login + "] успішно зареєстрований з ID: " + idCounter);
            idCounter++;
        }
    }

    public void loginUser(String login, String password) {
        for (User user : users) {
            if (user.getName().equals(login) && user.getPassword().equals(password)) {
                user.setLoggedIn(true);
                user.setLastLoginDate(LocalDateTime.now());
                System.out.println("Користувач [" + login + "] успішно увійшов у систему.");
                return;
            }
        }
        System.out.println("Неможливо ідентифікувати або аутентифікувати користувача");
    }

    public void logoutUser(int userId) {
        for (User user : users) {
            if (user.getId() == userId) {
                if (user.isLoggedIn()) {
                    user.setLoggedIn(false);
                    System.out.println("Користувач з ID " + userId + " [" + user.getName() + "] вийшов із системи.");
                } else {
                    System.out.println("Користувач з ID " + userId + " і так не був у системі.");
                }
                return;
            }
        }
        System.out.println("Користувача з ID " + userId + " не знайдено.");
    }

    public boolean isUserRegistered(String login) {
        return users.contains(new User(0, login, ""));
    }

    public void removeUser(int id) {
        Iterator<User> iterator = users.iterator();
        while (iterator.hasNext()) {
            User user = iterator.next();
            if (user.getId() == id) {
                iterator.remove();
                System.out.println("Користувача з ID " + id + " [" + user.getName() + "] успішно видалено.");
                return;
            }
        }
        System.out.println("Неможливо видалити: користувача з ID " + id + " не знайдено.");
    }

    public void printTotalUniqueUsers() {
        System.out.println("Кількість унікальних користувачів: " + users.size());
    }

    public void displayAllUsers() {
        System.out.println("--- Список усіх користувачів в системі ---");
        for (User user : users) {
            System.out.println(user);
        }
    }
}