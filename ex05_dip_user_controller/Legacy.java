class User {
    private final String email;
    public User(String email) { this.email = email; }
    public String getEmail() { return email; }
}

interface UserRepository {
    void save(User u);
}

interface EmailService {
    void sendWelcome(String email);
}

class MySqlUserRepository implements UserRepository{

    @Override
    public void save(User u) {
        System.out.println("Saving user " + u.getEmail() + " to MySQL");
    }
}

class SmtpEmailService implements EmailService{

    @Override
    public void sendWelcome(String email) {
        System.out.println("Sending welcome to " + email);
    }
}

class UserController {
    private UserRepository repo;
    private EmailService email;

    public UserController(UserRepository repo, EmailService email) {
        this.repo = repo;
        this.email = email;
    }

    public void register(User u) {
        repo.save(u);
        email.sendWelcome(u.getEmail());
    }
}

class Main5 {
    public static void main(String[] args) {
        UserRepository userRepository = new MySqlUserRepository();
        EmailService emailService = new SmtpEmailService();
        UserController userController = new UserController(userRepository, emailService);

        User user = new User("raquel@gmail.com");
        userController.register(user);
    }
}
