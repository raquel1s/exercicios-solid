import java.util.ArrayList;
import java.util.List;

class Invoice {
    private final String id;
    private final String customerEmail;
    private final double total;

    public Invoice(String id, String customerEmail, double total) {
        this.id = id;
        this.customerEmail = customerEmail;
        this.total = total;
    }

    public String getId() {
        return id;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public double getTotal() {
        return total;
    }
}

class InvoiceService {

    private Repository repository;
    private EmailNotifier emailNotifier;
    private InvoiceCalculator invoiceCalculator;

    public InvoiceService(Repository repository, EmailNotifier emailNotifier, InvoiceCalculator invoiceCalculator) {
        this.repository = repository;
        this.emailNotifier = emailNotifier;
        this.invoiceCalculator = invoiceCalculator;
    }

    double calculateTotal(java.util.List<Double> items, double tax) {
        return invoiceCalculator.calculateTotal(items, tax);
    }

    void saveToDb(Invoice inv) {
        repository.save(inv);
    }

    void sendEmail(Invoice inv) {
        emailNotifier.sendEmail(inv);
    }
}

class InvoiceCalculator {
    double calculateTotal(java.util.List<Double> items, double tax) {
        double sum = 0;
        for (Double i : items) sum += i;
        return sum * (1 + tax);
    }
}

class InvoiceRepository implements Repository {
    @Override
    public void save(Invoice inv) {
        try (java.sql.Connection conn = java.sql.DriverManager.getConnection("jdbc:mysql://localhost:3306/app", "user", "pass")) {
            var ps = conn.prepareStatement("INSERT INTO invoice(id,total) VALUES (?,?)");
            ps.setString(1, inv.getId());
            ps.setDouble(2, inv.getTotal());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace(); // legacy: mixes concerns and swallows exceptions
        }
    }
}

class InvoiceNotifier implements EmailNotifier{
    @Override
    public void sendEmail(Invoice inv) {
        System.out.println("Email sent to " + inv.getCustomerEmail());
    }
}

interface Repository {
    void save(Invoice inv);
}

interface EmailNotifier {
    void sendEmail(Invoice inv);
}

class Main {
    private static InvoiceCalculator invoiceCalculator = new InvoiceCalculator();
    private static EmailNotifier emailNotifier = new InvoiceNotifier();
    private static Repository repository = new InvoiceRepository();
    private static InvoiceService invoiceService = new InvoiceService(repository, emailNotifier, invoiceCalculator);

    public static void main(String[] args) {
        Invoice invoice = new Invoice("1", "raquel_silva10@gmail.com", 200);

        List<Double> items = new ArrayList<>();
        items.add(50.6);
        items.add(40.65);
        items.add(20.56);

        invoiceService.calculateTotal(items, 0.4);
        invoiceService.saveToDb(invoice);
        invoiceService.sendEmail(invoice);
    }
}