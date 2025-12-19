public class Main {

    static abstract class UserTemplate {

        protected void validateUsername(String username) {
            if (username == null || username.isEmpty()) {
                throw new IllegalArgumentException(
                        "Ошибка: имя пользователя не может быть пустым."
                );
            }
        }

        protected void validateEmail(String email) {
            if (email == null || email.isEmpty()) {
                throw new IllegalArgumentException(
                        "Ошибка: email не может быть пустым."
                );
            }
        }
    }

    static class UserManagement extends UserTemplate {

        public void addUser(String username, String email) {
            validateUsername(username);
            validateEmail(email);
            System.out.println(
                    "Пользователь добавлен: " + username + " с email: " + email
            );
        }

        public void updateUser(String username, String email) {
            validateUsername(username);
            validateEmail(email);
            System.out.println(
                    "Пользователь обновлен: " + username + " с новым email: " + email
            );
        }

        public void deleteUser(String username) {
            validateUsername(username);
            System.out.println(
                    "Пользователь удален: " + username
            );
        }
    }

    public static void main(String[] args) {
        UserManagement manager = new UserManagement();

        manager.addUser("JohnDoe", "john.doe@example.com");
        manager.updateUser("JohnDoe", "john.new@example.com");
        manager.deleteUser("JohnDoe");
    }
}
