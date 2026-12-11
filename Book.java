// 660610808 Kamonsak Maneewong

public class Book {
    // Fields (คุณสมบัติของหนังสือ)
    private String title;
    private String author;
    private double price;

    // 1. Default constructor (ไม่รับพารามิเตอร์)
    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.price = 0.0;
    }

    // 2. Parameterized constructor (รับค่าเริ่มต้นครบทุกตัวแปร)
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        // ป้องกันกรณีตั้งราคาเริ่มต้นติดลบ
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Invalid price! Setting price to 0.0.");
            this.price = 0.0;
        }
    }

    // 3. Method แสดงรายละเอียดหนังสือ
    public void displayDetails() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }

    // 4. Method อัปเดตราคาหนังสือ (พร้อมดักเงื่อนไขราคาติดลบตามโจทย์ถาม)
    public void updatePrice(double newPrice) {
        if (newPrice >= 0) {
            this.price = newPrice;
        } else {
            System.out.println("Invalid price! Price cannot be negative.");
        }
    }

    // 5. Method คำนวณและอัปเดตราคาหลังหักส่วนลด (Lab 02-2)
    public void applyDiscount(double discountPercentage) {
        if (discountPercentage > 0.00 && discountPercentage < 100.00) {
            double discountAmount = this.price * (discountPercentage / 100.0);
            this.price -= discountAmount;
            System.out.printf("Applied %.2f%% discount. Updated price: %.2f%n", discountPercentage, this.price);
        } else {
            System.out.println("Invalid discount percentage (" + discountPercentage + "%). Discount must be greater than 0.00 and less than 100.00.");
        }
    }
}