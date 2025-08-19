import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface Reader {
    Scanner scanner = new Scanner(System.in);
}

abstract class Document implements Reader {
    protected List<String> content = new ArrayList<>();
    protected String title;
    
    // Template method
    public final void generateDocument() {
        initializeDocument();
        createHeader();
        createBody();
        createFooter();
        printDocument();
    }
    
    protected abstract void initializeDocument();
    
    private void createHeader() {
        content.add(title);
        
        System.out.print("Enter company name: ");
        String companyName = scanner.nextLine();
        if (companyName.isEmpty()) throw new IllegalArgumentException("Error: Company name cannot be empty.");
        
        System.out.print("Enter date (DD/MM/YYYY): ");
        String date = scanner.nextLine();
        if (date.isEmpty()) throw new IllegalArgumentException("Date cannot be empty.");
        
        content.add("Company: " + companyName);
        content.add("Date: " + date);
    }
    
    protected abstract void createBody();
    
    protected void createFooter() {
        content.add("Prepared by: AutoDoc System");
    }
    
    protected void printDocument() {
        System.out.println("\n=== Printing Document ===");
        for (String line : content) {
            System.out.println(line);
        }
        System.out.println("=========================");
    }
    
    protected boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}

class Invoice extends Document {
    @Override
    protected void initializeDocument() {
        title = "=== INVOICE ===";
    }
    
    @Override
    protected void createBody() {
        System.out.print("Enter total amount: ");
        String amountStr = scanner.nextLine();
        
        if (!isNumeric(amountStr)) {
            throw new IllegalArgumentException("Error: Total amount must be numeric.");
        }
        
        double totalAmount = Double.parseDouble(amountStr);
        
        if (totalAmount <= 0) {
            throw new IllegalArgumentException("Error: Total amount must be positive.");
        }
        
        content.add("Total Due: €" + totalAmount);
    }
    
    @Override
    protected void createFooter() {
        super.createFooter();
        content.add("Document Type: INVOICE");
    }
}

class Report extends Document {
    @Override
    protected void initializeDocument() {
        title = "=== REPORT ===";
    }
    
    @Override
    protected void createBody() {
        System.out.print("Enter report summary: ");
        String summary = scanner.nextLine();
        
        if (summary.isEmpty()) {
            System.out.println("Warning: Summary is empty.");
        }
        
        content.add("Report Summary: " + summary);
    }
    
    @Override
    protected void createFooter() {
        content.add("Reviewed by: Management Department");
    }
}

class Receipt extends Document {
    @Override
    protected void initializeDocument() {
        title = "=== RECEIPT ===";
    }
    
    @Override
    protected void createBody() {
        System.out.print("Enter amount paid: ");
        String amountStr = scanner.nextLine();
        
        if (!isNumeric(amountStr)) {
            throw new IllegalArgumentException("Error: Amount paid must be a number.");
        }
        
        double amountPaid = Double.parseDouble(amountStr);
        
        if (amountPaid <= 0) {
            throw new IllegalArgumentException("Amount paid must be positive.");
        }

        System.out.print("Enter number of items: ");
        String itemsStr = scanner.nextLine();
        
        if (!isNumeric(itemsStr)) {
            throw new IllegalArgumentException("Error: Number of items must be positive.");
        }
        
        int itemsCount = Integer.parseInt(itemsStr);
        
        if (itemsCount <= 0) {
            throw new IllegalArgumentException("Error: Items count must be positive.");
        }
        
        double pricePerItem;
        try {
            pricePerItem = amountPaid / itemsCount;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Cannot divide by zero.");
        }
        
        content.add("Total Paid: €" + amountPaid);
        content.add("Items Purchased: " + itemsCount);
        content.add("Price per Item: €" + pricePerItem);
    }
    
    @Override
    protected void createFooter() {
        super.createFooter();
        content.add("Document Type: RECEIPT");
    }
}

public class DocumentGenerator implements Reader {
    public static void main(String[] args) {
        try {
            System.out.println("Choose document type: (INV) Invoice, (REP) Report, (REC) Receipt");
            String choice = scanner.nextLine();
            
            Document document;
            switch (choice) {
                case "INV":
                    document = new Invoice();
                    break;
                case "REP":
                    document = new Report();
                    break;
                case "REC":
                    document = new Receipt();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid choice. Exiting.");
            }
            
            document.generateDocument();
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
