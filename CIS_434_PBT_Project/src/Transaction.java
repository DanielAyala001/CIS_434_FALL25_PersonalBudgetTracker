public class Transaction {

    private int id;
    private String date;
    private String category;
    private String type;
    private double amount;

    // Constructor with ID
    public Transaction(int id, String date, String category, String type, double amount) {
        this.id = id;
        this.date = date;
        this.category = category;
        this.type = type;
        this.amount = amount;
    }

    // Constructor without ID (for INSERT)
    public Transaction(String date, String category, String type, double amount) {
        this.date = date;
        this.category = category;
        this.type = type;
        this.amount = amount;
    }

    public int getId() { return id; }
    public String getDate() { return date; }
    public String getCategory() { return category; }
    public String getType() { return type; }
    public double getAmount() { return amount; }

    @Override
    public String toString() {
        return id + " | " + date + " | " + category + " | " + type + " | $" + amount;
    }
}
