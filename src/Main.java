import java.util.Scanner;

public class Main {
    // таймер для замера времени
    static class DebugTimer {
        private long start;
        private String name;

        public DebugTimer(String name) {
            this.name = name;
            this.start = System.currentTimeMillis();
            System.out.println("[TIMER] " + name + " начат");
        }
        public void stop() {
            long time = System.currentTimeMillis() - start;
            System.out.println("[TIMER] " + name + " завершен (" + time + " мс)");
        }
    }
    // логгер для отладочных сообщений
    static class DebugLogger {
        public static void msg(String text) {
            System.out.println("[LOG] " + text);
        }
        public static void pwd(String p, boolean ok) {
            System.out.println("[LOG] Пароль: " + p + " (" + p.length() + " симв) - " + (ok ? "OK" : "ОШИБКА"));
        }
    }
    // исключение для неверного пароля
    static class InvalidPasswordException extends RuntimeException {
        public InvalidPasswordException(String message) {
            super(message);
        }
    }
    // проверка пароля
    static class PasswordChecker {
        public static void checkPassword(String password) {
            DebugLogger.msg("Проверка...");

            if (password.length() < 6) {
                DebugLogger.msg("Короткий!");
                throw new InvalidPasswordException("Пароль слишком короткий!");
            }

            DebugLogger.msg("Годный пароль");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите пароль:");

        DebugTimer t = new DebugTimer("Ввод");
        String pwd = sc.nextLine();

        try {
            PasswordChecker.checkPassword(pwd);
            DebugLogger.pwd(pwd, true);
            System.out.println("Пароль принят!");
        } catch (InvalidPasswordException ex) {
            DebugLogger.pwd(pwd, false);
            System.out.println("Ошибка: " + ex.getMessage());
        } finally {
            t.stop();
        }
        sc.close();
    }
}
