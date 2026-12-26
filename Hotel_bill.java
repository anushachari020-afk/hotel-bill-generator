
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Hotel_bill {

    private static final String HOTEL_NAME = "Shenoy Hotel";
    private static final String PASSWORD = "1234567890";

    private static final Path RECEIPT_FILE = Path.of("Hotel.txt");
    private static final Path SALES_FILE = Path.of("Sales.txt");
    private static final Path REPORT_FOLDER = Path.of("DailyReports");

    private static final String[] ITEM_NAMES = {
        "Masala Dosa", "Neer Dosa", "Puri Sagu",
        "Idli Sambar", "Pulav", "Upittu",
        "Bhonda Soup", "Bajji", "Kesari Bath",
        "Set Dosa", "Coffee", "Tea"
    };

    private static final int[] ITEM_PRICES = {
        35, 30, 40, 30, 40, 25,
        25, 20, 25, 35, 10, 10
    };

    private static final DateTimeFormatter DATE_FORMAT =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static final DateTimeFormatter TIME_FORMAT =
        DateTimeFormatter.ofPattern("hh:mm:ss a");

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {

            boolean running = true;

            while (running) {

                System.out.println("\n================================");
                System.out.println("       WELCOME TO SHENOY HOTEL");
                System.out.println("================================");
                System.out.println("1. Food Menu");
                System.out.println("2. (OFFICE PURPOSE ONLY)");
                System.out.println("3. Exit");
                System.out.println("================================");

                int choice = readInt(
                    scanner, "Enter your choice: ", 1, 3
                );

                switch (choice) {

                    case 1:
                        generateBill(scanner);
                        break;

                    case 2:
                        dailyEarnings(scanner);
                        break;

                    case 3:
                        System.out.println("Thank you! Goodbye!");
                        running = false;
                        break;
                }
            }

        } catch (IOException exception) {

            System.out.println(
                "File error: " + exception.getMessage()
            );
        }
    }

    // CUSTOMER BILL GENERATION

    private static void generateBill(Scanner scanner)
            throws IOException {

        Map<Integer, Integer> order = new LinkedHashMap<>();

        System.out.println("\n========== HOTEL MENU ==========");

        displayMenu();

        while (true) {

            int itemNumber = readInt(
                scanner,
                "Enter item number (1-12): ",
                1, ITEM_NAMES.length
            );

            int quantity = readInt(
                scanner,
                "Enter quantity: ",
                1, Integer.MAX_VALUE
            );

            order.merge(itemNumber, quantity, Integer::sum);

            System.out.print(
                "Would you like to order another item? (y/n): "
            );

            String answer = scanner.nextLine().trim();

            if (!answer.equalsIgnoreCase("y")) {
                break;
            }
        }

        if (order.isEmpty()) {
            System.out.println("No items ordered.");
            return;
        }

        LocalDate today = LocalDate.now();

        int billNumber = getNextBillNumber(today);

        String receipt = createReceipt(order, billNumber);

        saveReceipt(receipt);

        long total = calculateTotal(order);

        saveSale(today, billNumber, total);

        System.out.println("\nBILL GENERATED SUCCESSFULLY!");
        System.out.println(receipt);

        System.out.println(
            "Receipt saved in: " +
            RECEIPT_FILE.toAbsolutePath()
        );

        openNotepad(RECEIPT_FILE);
    }

    // DISPLAY FOOD MENU

    private static void displayMenu() {

        System.out.printf(
            "%-5s %-20s %s%n",
            "No.", "Item", "Price (Rs.)"
        );

        System.out.println("------------------------------------------");

        for (int i = 0; i < ITEM_NAMES.length; i++) {

            System.out.printf(
                "%-5d %-20s %d%n",
                i + 1,
                ITEM_NAMES[i],
                ITEM_PRICES[i]
            );
        }

        System.out.println("------------------------------------------");
    }

    // INPUT VALIDATION

    private static int readInt(
        Scanner scanner,
        String prompt,
        int minimum,
        int maximum
    ) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {

                int value = Integer.parseInt(input);

                if (value >= minimum && value <= maximum) {
                    return value;
                }

            } catch (NumberFormatException exception) {
                // Ask again for valid input.
            }

            System.out.println(
                "Please enter a valid number between " +
                minimum + " and " + maximum + "."
            );
        }
    }

    // CALCULATE BILL TOTAL

    private static long calculateTotal(
        Map<Integer, Integer> order
    ) {

        long total = 0;

        for (Map.Entry<Integer, Integer> entry : order.entrySet()) {

            int itemNumber = entry.getKey();
            int quantity = entry.getValue();

            total += (long) ITEM_PRICES[itemNumber - 1] * quantity;
        }

        return total;
    }

    // GET DAILY BILL NUMBER

    private static int getNextBillNumber(LocalDate today)
            throws IOException {

        if (!Files.exists(SALES_FILE)) {
            return 1;
        }

        int count = 0;

        for (String line : Files.readAllLines(SALES_FILE)) {

            String[] parts = line.split("\\|");

            if (parts.length == 3 &&
                parts[0].equals(today.toString())) {

                count++;
            }
        }

        return count + 1;
    }

    // GENERATE CUSTOMER RECEIPT

    private static String createReceipt(
        Map<Integer, Integer> order,
        int billNumber
    ) {

        LocalDateTime now = LocalDateTime.now();

        StringBuilder receipt = new StringBuilder();

        long grandTotal = calculateTotal(order);

        receipt.append("\n========================================\n");
        receipt.append("              ").append(HOTEL_NAME).append("\n");
        receipt.append("========================================\n");

        receipt.append("Bill No : ").append(billNumber).append("\n");

        receipt.append("Date    : ")
            .append(now.format(DATE_FORMAT)).append("\n");

        receipt.append("Time    : ")
            .append(now.format(TIME_FORMAT)).append("\n");

        receipt.append("----------------------------------------\n");

        receipt.append(
            String.format(
                "%-5s %-18s %7s %10s%n",
                "No.", "Item", "Qty", "Total"
            )
        );

        receipt.append("----------------------------------------\n");

        for (Map.Entry<Integer, Integer> entry : order.entrySet()) {

            int itemNumber = entry.getKey();
            int quantity = entry.getValue();

            long itemTotal =
                (long) ITEM_PRICES[itemNumber - 1] * quantity;

            receipt.append(
                String.format(
                    "%-5d %-18s %7d %10d%n",
                    itemNumber,
                    ITEM_NAMES[itemNumber - 1],
                    quantity,
                    itemTotal
                )
            );
        }

        receipt.append("----------------------------------------\n");

        receipt.append(
            String.format(
                "%-31s Rs. %d%n",
                "GRAND TOTAL:",
                grandTotal
            )
        );

        receipt.append("========================================\n");
        receipt.append("                 Thank you!\n");
        receipt.append("========================================\n");

        return receipt.toString();
    }

    // SAVE ALL CUSTOMER BILLS

    private static void saveReceipt(String receipt)
            throws IOException {

        Files.writeString(
            RECEIPT_FILE,
            receipt + System.lineSeparator(),
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }

    // SAVE SALES RECORD

    private static void saveSale(
        LocalDate date,
        int billNumber,
        long total
    ) throws IOException {

        String record =
            date + "|" + billNumber + "|" + total +
            System.lineSeparator();

        Files.writeString(
            SALES_FILE,
            record,
            StandardOpenOption.CREATE,
            StandardOpenOption.APPEND
        );
    }

    // DAILY EARNINGS WITH EMPLOYEE PASSWORD AND DATE SELECTION

    private static void dailyEarnings(Scanner scanner) {

        System.out.println("\n========== EMPLOYEE LOGIN ==========");

        System.out.print("Enter employee password: ");

        String password = scanner.nextLine();

        if (!password.equals(PASSWORD)) {

            System.out.println("Incorrect password! Access denied.");
            return;
        }

        System.out.println("\nAccess granted!");

        System.out.println("\n========== DAILY EARNINGS ==========");

        System.out.print("Enter date (dd/MM/yyyy): ");

        String dateInput = scanner.nextLine().trim();

        LocalDate selectedDate;

        try {

            selectedDate = LocalDate.parse(
                dateInput, DATE_FORMAT
            );

            if (selectedDate.isAfter(LocalDate.now())) {

                System.out.println(
                    "Future dates are not allowed."
                );

                return;
            }

        } catch (DateTimeParseException exception) {

            System.out.println(
                "Invalid date! Use dd/MM/yyyy."
            );

            return;
        }

        long totalEarnings = 0;
        int totalOrders = 0;

        try {

            if (Files.exists(SALES_FILE)) {

                for (String line : Files.readAllLines(SALES_FILE)) {

                    String[] parts = line.split("\\|");

                    if (parts.length != 3) {
                        continue;
                    }

                    if (parts[0].equals(selectedDate.toString())) {

                        totalOrders++;

                        totalEarnings += Long.parseLong(parts[2]);
                    }
                }
            }

            StringBuilder report = new StringBuilder();

            report.append("\n========================================\n");
            report.append("             SHENOY HOTEL\n");
            report.append("          DAILY EARNINGS REPORT\n");
            report.append("========================================\n");

            report.append("Date : ")
                .append(selectedDate.format(DATE_FORMAT))
                .append("\n");

            report.append("----------------------------------------\n");

            report.append("Total Orders   : ")
                .append(totalOrders)
                .append("\n");

            report.append("Daily Earnings : Rs. ")
                .append(totalEarnings)
                .append("\n");

            report.append("----------------------------------------\n");
            report.append("            END OF REPORT\n");
            report.append("========================================\n");

            String finalReport = report.toString();

            Files.createDirectories(REPORT_FOLDER);

            Path reportFile = REPORT_FOLDER.resolve(
                "Daily_Report_" + selectedDate + ".txt"
            );

            Files.writeString(
                reportFile,
                finalReport,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING
            );

            System.out.println(finalReport);

            System.out.println(
                "Report saved in: " +
                reportFile.toAbsolutePath()
            );

            openNotepad(reportFile);

        } catch (IOException | NumberFormatException exception) {

            System.out.println(
                "Unable to generate report: " +
                exception.getMessage()
            );
        }
    }

    // OPEN FILE IN NOTEPAD

    private static void openNotepad(Path file) {

        try {

            new ProcessBuilder(
                "notepad.exe",
                file.toAbsolutePath().toString()
            ).start();

        } catch (IOException exception) {

            System.out.println(
                "Could not open Notepad automatically."
            );
        }
    }
}
